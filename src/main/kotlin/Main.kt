// Kotlin notes application (build variant 3)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Notes(val id: Int, val name: String, val archived: String? = null)

fun main() {
    val items = mutableListOf<Notes>()
    items.add(Notes(1, "first"))

    val first: Notes? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
