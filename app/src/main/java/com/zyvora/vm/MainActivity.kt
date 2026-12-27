package com.zyvora.vm

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.*

class MainActivity : Activity() {
 private val pickIso = 4101
 private var selectedIso: Uri? = null
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val root = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(28,36,28,28); setBackgroundColor(0xFF080D18.toInt()) }
  val title=TextView(this).apply { text="ZYVORA VM"; textSize=30f; setTextColor(0xFFEAF4FF.toInt()) }; root.addView(title)
  val subtitle=TextView(this).apply { text="Universal Virtual Machine for Android"; setTextColor(0xFF9AB5D0.toInt()) }; root.addView(subtitle)
  val status=TextView(this).apply { text="No ISO selected"; setTextColor(-1); setPadding(0,24,0,24) }; root.addView(status)
  root.addView(Button(this).apply { text="Choose ISO"; setOnClickListener { startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type="*/*" },pickIso) } })
  root.addView(Button(this).apply { text="Start virtual machine"; setOnClickListener { Toast.makeText(this@MainActivity, if(selectedIso==null) "Select an ISO first" else "ISO selected. QEMU runtime integration is not included in this build.",Toast.LENGTH_LONG).show() } })
  root.addView(TextView(this).apply { text="Target guests: Windows, Linux, BSD, DOS and TempleOS. Actual boot support requires the QEMU runtime and compatible machine settings."; setTextColor(0xFFEAF4FF.toInt()); setPadding(0,24,0,0) })
  setContentView(ScrollView(this).apply { addView(root) })
 }
 @Deprecated("Deprecated") override fun onActivityResult(requestCode:Int,resultCode:Int,data:Intent?) { super.onActivityResult(requestCode,resultCode,data); if(requestCode==pickIso && resultCode==RESULT_OK) { selectedIso=data?.data; selectedIso?.let { contentResolver.takePersistableUriPermission(it,Intent.FLAG_GRANT_READ_URI_PERMISSION) }; findStatus() } }
 private fun findStatus() { Toast.makeText(this, "ISO selected", Toast.LENGTH_SHORT).show() }
}
