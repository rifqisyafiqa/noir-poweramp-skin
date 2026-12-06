package com.poweramp.v3.sampleskin

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import com.maxmpz.poweramp.player.PowerampAPIHelper.getPowerampPackageName

class SkinInfoActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_skin_info)
    }

    fun startWithSkin(view: View?) {
        val pak = getPowerampPackageName(this, false)
        if(pak == null) {
            Toast.makeText(this, R.string.skin_poweramp_not_installed, Toast.LENGTH_LONG).show()
            return
        }
        startActivity(Intent(Intent.ACTION_MAIN)
            .setClassName(pak, "com.maxmpz.audioplayer.StartupActivity")
            .putExtra("theme_pak", packageName)
            .putExtra("theme_id", R.style.NoirSkin))
        finish()
    }
}
