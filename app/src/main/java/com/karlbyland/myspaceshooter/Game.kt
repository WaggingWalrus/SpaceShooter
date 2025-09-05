package com.karlbyland.myspaceshooter

import android.content.Context
import android.view.SurfaceView
import kotlinx.coroutines.Runnable

class Game(context: Context) : SurfaceView(context), Runnable {
    override fun run() {
        //While isRunning
            //Update game state
            //Render game state
    }

    fun pause() {
        //join the thread(Stop the game from processing

    }

    fun resume() {
        //Create a new thread
        //Set isRunning true
        //Start the thread
    }
}