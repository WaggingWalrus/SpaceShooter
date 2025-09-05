package com.karlbyland.myspaceshooter

import android.content.Context
import android.util.Log
import android.view.SurfaceView
import kotlinx.coroutines.Runnable

class Game(context: Context) : SurfaceView(context), Runnable {
    private val TAG = "Game"
    lateinit var gameThread : Thread
    @Volatile var isRunning: Boolean = true

    override fun run() {
        while(isRunning) {
            update()
            render()
        }
    }

    private fun render() {
        //Lock and acquire a surface to draw to
        //Draw all entities
        //Unlock the surface, and post it to the system for drawing
    }

    private fun update() {
        //Updates entities
        Log.d(TAG, "Update(")
    }

    fun onPause() {
        //join the thread(Stop the game from processing
        isRunning = false
        gameThread.join()
        Log.d(TAG, "onPause(")

    }

    fun onResume() {
        isRunning = true
        gameThread = Thread(this)
        gameThread.start()
        Log.d(TAG, "onResume(")
        //Create a new thread
        //Set isRunning true
        //Start the thread
    }
}