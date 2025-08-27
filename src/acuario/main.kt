package acuario

fun construirAcuario () {
    val acuario6 = Acuario(25, 25, 40)
    acuario6.imprimirTamaño()

    val miTorre = TanqueTorre(diametro = 25, alto = 40)
    miTorre.imprimirTamaño()
}
fun main() {
    construirAcuario()

}

