//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val string1 = "Hello"
    println(getStringLength(string1))
    val string2: String? = null
    println(getStringLength(string2))
    val string3 = ""
    println(getStringLength(string3))
}

fun getStringLength(text: String?): Int {
    return text?.length ?: 0
}

fun processValueWithIsAndAs(value: Any?): Any{
    if (value is String){
        return value.length
    }

    val intValue = value as? Int
    if (intValue != null){
        return intValue * intValue
    }

    if (value == null){
        return -1
    }

    return 0
}