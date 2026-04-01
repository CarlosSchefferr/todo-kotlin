package br.edu.satc.todolistcompose.data

import android.content.Context
import android.content.SharedPreferences

class SettingsManager(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    fun setThemeMode(mode: Int) {
        sharedPreferences.edit().putInt("theme_mode", mode).apply()
    }

    fun getThemeMode(): Int {
        return sharedPreferences.getInt("theme_mode", 0) // 0: Auto, 1: Light, 2: Dark
    }
}