package variaveis_e_tipo_de_dados

fun main(){
    /*
        Byte -> UByte
        Short ->UShort
        Int -> UInt
        Long -> ULong
     */

    val uI = 100u
    val uL = 100u;

    val i2: Int = uI.toInt()
    val l2: Long = uL.toLong()

    //Sempre levar em consideração ao se converter numeros unsainged que eles sejam positivos e não negativos.
    val uI2 = -20;
    val uI3 = uI2.toUInt()
}