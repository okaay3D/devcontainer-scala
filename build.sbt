val scala3Version = "3.4.1" // Oder eine neuere Version, falls verfügbar

lazy val root = project
  .in(file("."))
  .settings(
    name := "mein-scala-projekt",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.18" % Test
  )