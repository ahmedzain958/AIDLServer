package com.zainco.aidlserver

import android.app.Service
import android.content.Intent
import android.os.IBinder

class MyService : Service() {
    private val binder = object : IMyAidlInterface.Stub() {
        override fun calculate(a: Int, b: Int): Int = a.plus(b)

        override fun getMessage(): String? = "Connect"

        override fun transformation(dummy: Dummy?): Dummy? = Dummy(
            name = dummy?.name?.plus("transformation").toString(),
            age = dummy?.age?.plus(18) ?: 0
        )

    }

    override fun onBind(intent: Intent?): IBinder? {
        return binder
    }
}