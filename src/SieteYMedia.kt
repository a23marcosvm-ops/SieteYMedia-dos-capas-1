import recursos.Baraja
import recursos.Carta


class SieteYMedia(){
    var baraja = Baraja()
    var cartasJugador = mutableListOf<Carta>()
    var cartasBanca = mutableListOf<Carta>()

    init {
        baraja.barajar()
    }

    fun valorJugador(): Double{
        return valorCartas(cartasJugador)
    }
    fun valorBanca(): Double{
        return valorCartas(cartasBanca)
    }
    fun pedirCarta():Carta{
        var carta = baraja.darCartas(1).first()
        cartasJugador.add(carta)
        return carta
    }
    fun pedirCartaBanca():Carta{
        var carta = baraja.darCartas(1).first()
        cartasBanca.add(carta)
        return carta
    }
    fun valorCartas(cartas: List<Carta>): Double{
        var carta = cartas.sumOf {
            if (it.numero > 7) 0.5 else it.numero.toDouble()
        }
        return carta
    }


}