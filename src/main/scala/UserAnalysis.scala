// 1. Case Classes: Perfect for immutable data.
// They automatically get toString, equals, hashCode and more.
case class User(name: String, age: Option[Int], isActive: Boolean)

// Extension Methods (Scala 3): Adds a new method to the String class!
extension (s: String) {
  def greet: String = s"Hello, $s!"
}

@main def runUserAnalysis(): Unit = {

  // A list of users. Note the use of `val` for immutability.
  val users = List(
    User("Alice", Some(30), true),
    User("Bob", Some(25), false),
    User("Charlie", None, true), // Charlie has not provided an age
    User("Diana", Some(42), true)
  )

  println("--- Original User List ---")
  users.foreach(println)
  println("-" * 30)

  // 2. Collections-API: Find the names of all active users with age.
  // We chain the operations: filter, filter, and then transform (map).
  val activeUserNames = users
    .filter(_.isActive) // Keep only users where isActive is true
    .flatMap(_.age)     // Extract the age; `flatMap` removes `None` values
                        // and "unpacks" the `Some` values.
    .map(age => s"An active user is $age years old.")

  println("--- Analysis via Method Chaining ---")
  activeUserNames.foreach(println)
  println("-" * 30)


  // 3. For-Comprehension: The same logic, but often more readable.
  // This is "syntactic sugar" for the `flatMap`/`map` chain above.
  val activeUsersForComp = for {
    user <- users if user.isActive // Take each user if they are active
    age  <- user.age               // ... and "unpack" their age (skips users without age)
  } yield s"${user.name.greet} You are ${age} and active!"

  println("--- Analysis via For-Comprehension ---")
  activeUsersForComp.foreach(println)
  println("-" * 30)


  // 4. Pattern Matching: Give a description for the first user.
  println("--- Pattern Matching for the first User ---")
  val firstUser = users.head
  val description = firstUser match {
    case User(name, Some(age), true) if age > 25 =>
      s"$name is over 25 ($age) and active."
    case User(name, Some(age), true) =>
      s"$name ($age) is active."
    case User(name, None, true) =>
      s"$name (age unknown) is active."
    case User(name, _, false) =>
      s"$name is inactive."
    case _ => "Unknown case." // Fallback for everything else
  }
  println(description)
  println("-" * 30)
}