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

    // Kamera: apply lalu also untuk log dan menambahkan ke list
    SmartDevice("Ezviz Outdoor", "Camera").apply {
        isOnline = true
        powerLoad = 5
    }.also {
        println("(LOG) Kamera terhubung")
        homeDevices.add(it)
    }

    // AC: run menghasilkan perangkat baru, hasilnya ditangkap lalu ditambahkan
    val acUnit = run {
        SmartDevice("Daikin Inverter (Kabel 3x2.5)", "HVAC", false, 800)
    }
    homeDevices.add(acUnit)

    // Alat pakan peliharaan
    homeDevices.add(SmartDevice("Picolo's Auto Feeder", "Pet Care", true, 10))
}