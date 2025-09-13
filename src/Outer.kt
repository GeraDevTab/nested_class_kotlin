class Outer {
    class Nested {
        fun hello() = "Hello from Nested class"
    }
}

fun main() {
    val nested = Outer.Nested()
    println(nested.hello())
}