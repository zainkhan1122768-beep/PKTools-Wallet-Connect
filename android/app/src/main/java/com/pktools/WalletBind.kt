package com.pktools

import android.content.Context
import android.content.Intent
import android.net.Uri

class WalletBind {

    fun openWalletConnection(context: Context) {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://easypay.press")
        )
        context.startActivity(intent)
    }
}
