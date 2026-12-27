package com.zyvora.vm

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.*
import android.view.Gravity

class MainActivity : Activity() {
    private val pickIso = 4101
    private var selectedIso: Uri? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 28)
            setBackgroundColor(0xFF080D18.toInt())
        }
        fun label(text: String, size: Float = 16f) = TextView(this).apply {
            this.text = text; textSize = size; setTextColor(0xFFEAF4FF.toInt())
            setPadding(0, 12, 0, 12)
        }
        root.addView(label("ZYVORA VM", 30f))
        root.addView(label("Universal Virtual Machine for Android"))
        val status = label("No ISO selected")
        val choose = Button(this).apply { text = "Choose ISO"; setOnClickListener {
            startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE); type = "*/*"
            }, pickIso)
        } }
        root.addView(choose)
        root.addView(status)
        val info = label("Quick Boot\nSelect an ISO to prepare a virtual machine.\n\nVM Manager\nMultiple machine profiles, virtual disks, snapshots and device settings are planned.\n\nSupported targets depend on QEMU machine and CPU emulation: Windows, Linux, BSD, DOS and TempleOS (x86-64).", 15f)
        root.addView(info)
        val run = Button(this).apply {
            text = "Start virtual machine"
            setOnClickListener {
                Toast.makeText(this@MainActivity,
                    if (selectedIso == null) "Select an ISO first" else "QEMU engine is not bundled yet. ISO selected successfully.",
                    Toast.LENGTH_LONG).show()
            }
        }
        root.addView(run)
        setContentView(ScrollView(this).apply { addView(root) })
    }
    @Deprecated("Deprecated in Android API")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == pickIso && resultCode == RESULT_OK) {
            selectedIso = data?.data
            selectedIso?.let { contentResolver.takePersistableUriPermission(it, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            Toast.makeText(this, "ISO selected", Toast.LENGTH_SHORT).show()
        }
    }
}
