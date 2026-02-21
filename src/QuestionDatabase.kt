import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.File

class QuestionDatabase {
    //Declaramos objeto tipo gson para leer el Json
    private val gson = Gson()

    fun loadQuestions(): List<Question> {

        //Se declara variable tipo File que represente al json
        val file = File("kotlin_questions.json")

        //Condición en caso de que no se encuentre archivo
        require(file.exists()) {
            "No se ha encontrado el archivo .json"
        }

        //Leer json
        val json = file.readText()

        //Leer con token {} y guardar en lista
        val listType = object : TypeToken<List<Question>>() {}.type

        //Regresa la lista
        return gson.fromJson(json, listType)
    }
}
