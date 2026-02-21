import kotlin.system.exitProcess

fun main() {
    //Clase Game
    val game = Game();

    //Variable
    var opcion : Int;

    opcion = mostrarMenu();

    if(opcion == 1)
        jugar(game);
    else if(opcion == 2)
        exitProcess(0);
}

fun mostrarMenu():Int{
    var opcion : Int;

    println("*****           TRIAVIA KOTLIN            *****");
    println("***** Selecciona una opción para comenzar *****");
    println("1... Iniciar Juego");
    println("2... Salir")

    opcion = readln().toInt();
    return opcion;
}

fun jugar(game:Game){
    game.iniciarJuego();
}