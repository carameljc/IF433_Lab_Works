package oop_105783_HannaPaulineHaryono.Week11

fun main() {
    val homeDevices = mutableListOf<SmartDevice>()

    // Lampu: apply untuk setup, also untuk menambahkan ke list
    SmartDevice("Philips WiZ Living Room", "Lighting").apply {
        isOnline = true
        powerLoad = 12
    }.also {
        homeDevices.add(it)
    }
}