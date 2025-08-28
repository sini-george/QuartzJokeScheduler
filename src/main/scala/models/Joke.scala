package models

import play.api.libs.json._

// A case class for the joke
case class Joke(setup: String, punchline: String)
// Companion object for JSON parsing
object Joke {
  implicit val reads: Reads[Joke] = Json.reads[Joke]
}
