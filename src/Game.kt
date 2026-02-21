import kotlin.system.exitProcess

class Game(){

    //Clases
    val qData = QuestionDatabase();

    //Variables
    var puntuacion : Int = 0;

    fun iniciarJuego(){
        //Lista con todas las preguntas
        val preguntas = obtenerListaJson();
        //Lista con todas las preguntas revueltas
        val shufllePreguntas = preguntas.shuffled();
        //Contador para solo hacer 5 preguntas por ronda
        var contador :Int = 0;
        var limite : Int = 5;
        //Variable para indicar si se equivocó el jugador
        var intento : Int = 1;

        for (question in shufllePreguntas) {

            do{
                mostrarPreguntas(question);
                intento = evaluarRespuesta(question, intento);
                if(intento == 2)
                    println("Intenta una vez más...")
            }while(intento == 2);
            intento = 1;

            contador ++;

            if(contador == limite){
                println("FIN DE LA RONDA... ");
                println("TOTAL DE BUENAS: $puntuacion");
                val malas = limite - puntuacion;
                println("TOTAL DE MALAS: $malas");
                if(limite != 10){
                    if(mostrarOpcionSeguir() == 2)
                        exitProcess(1);
                    else{
                        limite = 10;
                    }
                }else{
                    println("*** Fin del juego ***");
                    break;
                }

            }
        }
    }

    fun mostrarOpcionSeguir() : Int{
        println("***** Desea continuar con otra ronda? *****");
        println("1... Continuar");
        println("2... Salir");

        val opcion = readln().toInt();

        return opcion;
    }

    fun obtenerListaJson() : List<Question>{
        val questions = qData.loadQuestions();
        return questions;
    }

    fun mostrarPreguntas(question: Question){

        println(question.text);

        question.options.forEachIndexed { i, option ->
            println("$i: $option");
        }
    }

    fun evaluarRespuesta(question: Question, intento : Int) : Int{
        val opcion = readln().toInt();

        if (opcion == question.correctAnswerIndex) {
            println("RESPUESTA CORRECTA");
            puntuacion++
            return intento - 1;
        } else {
            println("RESPUESTA INCORRECTA...");
            return intento + 1;
        }


    }
}