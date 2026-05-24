data class Product(
    val product_id: String,
    val product_name: String,
    val price: Int,
    val is_available: Boolean
)

fun main() {

    // Membuat list produk
    val productList = listOf(

        Product(
            "P001",
            "Laptop Gaming X",
            15000000,
            true
        ),

        Product(
            "P002",
            "Mouse Wireless",
            250000,
            false
        ),

        Product(
            "P003",
            "Keyboard Mechanical",
            750000,
            true
        )
    )

    // Looping data
    for (product in productList) {

        // Cek produk tersedia
        if (product.is_available) {

            println(
                "Produk Tersedia: ${product.product_name} dengan harga Rp ${product.price}"
            )
        }
    }
}