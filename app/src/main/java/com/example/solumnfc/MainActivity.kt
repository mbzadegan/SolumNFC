
package com.example.solumnfc

import android.app.Activity
import android.os.Bundle
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.nfc.tech.NfcF
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity(),
    NfcAdapter.ReaderCallback {

    private var nfcAdapter: NfcAdapter? = null
    private lateinit var output: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        output = TextView(this).apply {
            textSize = 18f
            setPadding(40, 80, 40, 40)
            text = "SOLUM NFC Controller\n\n" +
                   "Bring your NFC tag near the phone..."
            setTextIsSelectable(true)
        }

        val scroll = ScrollView(this)
        scroll.addView(output)
        setContentView(scroll)

        nfcAdapter = NfcAdapter.getDefaultAdapter(this)

        if (nfcAdapter == null) {
            output.text = "NFC is not supported."
        } else if (nfcAdapter?.isEnabled == false) {
            output.text = "Please enable NFC."
        }
    }

    override fun onResume() {
        super.onResume()

        nfcAdapter?.enableReaderMode(
            this,
            this,
            NfcAdapter.FLAG_READER_NFC_F or
            NfcAdapter.FLAG_READER_SKIP_NDEF_CHECK,
            null
        )
    }

    override fun onPause() {
        nfcAdapter?.disableReaderMode(this)
        super.onPause()
    }

    private fun ByteArray.toHex(): String =
        joinToString(" ") {
            "%02X".format(it.toInt() and 0xFF)
        }

    override fun onTagDiscovered(tag: Tag) {

        val nfc = NfcF.get(tag) ?: return
        val log = StringBuilder()

        try {
            nfc.connect()
            nfc.timeout = 1000

            log.append("SOLUM NFC Controller\n\n")
            log.append("NFC-F tag detected!\n\n")
            log.append("ID: ${tag.id.toHex()}\n\n")
            log.append("System Code: ")
            log.append("${nfc.systemCode.toHex()}\n\n")
            log.append("PMm: ")
            log.append("${nfc.manufacturer.toHex()}\n\n")
            log.append("Max packet size: ")
            log.append("${nfc.maxTransceiveLength} bytes\n\n")

            log.append("Connection successful!\n\n")



            val commands = (0..60).map { block ->

                "Read Block $block" to
                        (byteArrayOf(0x10, 0x06) + tag.id +
                                byteArrayOf(
                                    0x01,
                                    0x0B, 0x00,
                                    0x01,
                                    0x80.toByte(),
                                    block.toByte()
                                ))
            }


            for ((name, command) in commands) {
                log.append("\n--- $name ---\n")
                log.append("TX: ${command.toHex()}\n")

                try {
                    val response = nfc.transceive(command)
                    log.append("RX: ${response.toHex()}\n")
                    android.util.Log.i("SolumNFC", "$name: ${response.toHex()}")
                } catch (e: Exception) {
                    log.append("Error: ${e.message}\n")
                }
            }

        } catch (e: Exception) {
            log.append("\nError: ${e.message}")
        } finally {
            try {
                nfc.close()
            } catch (_: Exception) {}
        }

        runOnUiThread {
            output.text = log.toString()
        }
    }
}
