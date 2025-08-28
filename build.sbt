import sbt.*

ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.3.6"

lazy val root = (project in file("."))
  .settings(
    name := "QuartzJokeScheduler",
    libraryDependencies ++= Seq(
      "org.quartz-scheduler" % "quartz"                            % "2.5.0",
      "com.typesafe.play"   %% "play-json"                         % "2.10.7",
    )
  )
