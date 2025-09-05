package com.karlbyland.myspaceshooter

import android.content.Context
import android.graphics.Color

import android.util.Log
import android.view.SurfaceHolder
import android.view.SurfaceView


class Game(context: Context) : SurfaceView(context), Runnable, SurfaceHolder.Callback {
    private val TAG = "Game"
    lateinit var gameThread : Thread
    @Volatile var isRunning: Boolean = true


    init{
        holder?.addCallback(this)
    }

    override fun run() {
        Log.d(TAG, "run()")
        while(isRunning) {
            update()
            render()
            Thread.sleep(16)
        }
    }

    private fun render() {
        val canvas = holder?.lockCanvas() ?: return
        canvas.drawColor(Color.BLUE)
        holder.unlockCanvasAndPost(canvas)

    }

    private fun update() {
        //Updates entities

    }

    fun onPause() {
        //join the thread(Stop the game from processing
        Log.d(TAG, "onPause()")

    }

    fun onResume() {

        Log.d(TAG, "onResume()")
    }

    override fun surfaceChanged(
        holder: SurfaceHolder,
        format: Int,
        width: Int,
        height: Int
    ) {
        Log.d(TAG, "SurfaceChanged()")
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        isRunning = true
        gameThread = Thread(this)
        gameThread.start()
        Log.d(TAG, "SurfaceCreated()")
    }

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        Log.d(TAG, "SurfaceDestroyed()")
        isRunning = false
        gameThread.join()
    }
}