package variaveis_e_tipo_de_dados

fun main(){

    val i1 = 10;
    val d1 = i1.toDouble()

    println(i1.javaClass)
    println(d1.javaClass)

    val l1 = d1.toLong()
    println(l1.javaClass)

    val i2 = 2000
    val b1 = i2.toByte()
    println(b1)
}