package schedulers

import models.Joke
import org.quartz.{Job, JobExecutionContext}
import play.api.libs.json.Json

import scala.io.Source
import scala.util.*
import play.api.libs.json._
// The Quartz job that fetches a joke
class JokeJob extends Job {
  override def execute(context: JobExecutionContext): Unit = {
    val url = "https://official-joke-api.appspot.com/random_joke"
    val result: Try[String] = Try {
      Source.fromURL(url).mkString
    }
    result match {
      case Success(jsonString) =>
        val json = Json.parse(jsonString)
        json.validate[Joke] match {
          case JsSuccess(joke, _) =>
            println(s"\nJoke of the moment:\n${joke.setup}\n${joke.punchline}\n")
          case JsError(errors) =>
            println(s"Failed to parse joke JSON: $errors")
        }
      case Failure(ex) =>
        println(s"Failed to fetch joke: ${ex.getMessage}")
    }
  }
}