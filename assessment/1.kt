data class Subscription(
    val id: Int,
    val userName: String,
    val platform: String?,
    val price: Int?,
    val duration: Int
)

fun Subscription.isAffordable(): Boolean {
    return (price ?: 0) <= 500
}

fun Subscription.displayDetails() {
    println("$id. $userName - ${platform ?: "Unknown"} - Rs.${price ?: 0}")
}

class SubscriptionReport {

    fun title(text: String) {
        println("\n===== $text =====")
    }

    fun show(text: String) {
        println(text)
    }
}
fun subscriptionReport(block: SubscriptionReport.() -> Unit) {
    SubscriptionReport().block()
}

fun main() {

   
    val subscriptions = listOf(
        Subscription(1, "ROHIT", "Netflix", 499, 1),
        Subscription(2, "AYUSH", "Amazon Prime", 299, 1),
        Subscription(3, "KAVYA", "Disney+ Hotstar", 899, 3),
        Subscription(4, "NITI", null, 199, 1),
        Subscription(5, "PRIYANSHU", "Netflix", 499, 1)
    )

    println("ALL OTT SUBSCRIPTIONS")
    subscriptions.forEach { it.displayDetails() }

    val platforms = subscriptions.map { it.platform ?: "Unknown" }
    println("\nOTT Platforms: $platforms")

    
    val affordable = subscriptions.filter { it.isAffordable() }

    println("\nAffordable Subscriptions:")
    affordable.forEach { println(it.platform ?: "Unknown") }

    
    val total = subscriptions.map { it.price ?: 0 }
        .reduce { a, b -> a + b }

    println("\nTotal Subscription Cost: Rs.$total")

    
    val groups = subscriptions.groupBy { it.platform ?: "Unknown" }

    println("\nSubscriptions by Platform:")
    groups.forEach { (platform, users) ->
        println("$platform: ${users.map { it.userName }}")
    }

    
    subscriptionReport {

        title("OTT SUBSCRIPTION REPORT")

        show("Total Subscriptions: ${subscriptions.size}")

        show("Affordable Subscriptions: ${affordable.size}")

        show("Total Subscription Cost: Rs.$total")

        show("\nPlatform Details:")

        groups.forEach { (platform, users) ->
            show("$platform: ${users.size} users")
        }
    }
}