package oop_105783_HannaPaulineHaryono.Week10

fun main() {
    val coinRepo = WalletRepository<Coin>()

    coinRepo.add(Coin("BTC", 0.5))
    coinRepo.add(Coin("ETH", 2.0))
    coinRepo.add(Coin("USDT", 1500.0))

    val response = ApiResponse("200 OK", coinRepo.getAll())

    println("=== CRYPTO WALLET DASHBOARD ===")
    println("Status: ${response.status}")
    response.data.forEach { coin ->
        println("Koin: ${coin.name}, Saldo: ${coin.balance}")
    }

    val txRepo = WalletRepository<Transaction>()
    txRepo.add(Transaction("TX001", 0.25))
    txRepo.add(Transaction("TX002", 150.0))
    txRepo.add(Transaction("TX003", 1.5))

    println("\n=== DAFTAR TRANSAKSI ===")
    txRepo.getAll().forEach { tx ->
        println("Transaksi ${tx.id}: ${tx.amount}")
    }

    println("\n=== TEST SEARCH ===")
    val found = coinRepo.search { it.name == "ETH" }
    found.forEach { println("Ditemukan: $it") }

    println("\n=== DASHBOARD SELESAI ===")
}