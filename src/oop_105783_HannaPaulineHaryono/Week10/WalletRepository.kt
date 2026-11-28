package oop_105783_HannaPaulineHaryono.Week10

class WalletRepository<T : Any> {
    private val items = mutableListOf<T>()

    fun add(item: T) {
        items.add(item)
    }

    fun getAll(): List<T> {
        return items
    }

    // Pencarian generik: kriteria pencarian (misal berdasarkan nama) ditentukan lewat lambda
    fun search(predicate: (T) -> Boolean): List<T> {
        return items.filter(predicate)
    }
}