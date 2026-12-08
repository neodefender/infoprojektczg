# InfoProjekt

Blank Java project (Maven).

## Requirements

- JDK 17 or newer
- Maven 3.9 or newer

## Build and run

```bash
mvn package
java -jar target/infoprojekt-1.0-SNAPSHOT.jar
```

Or run the main class directly from Maven:

```bash
mvn compile exec:java -Dexec.mainClass=de.neodefender.infoprojekt.Main
```

## Project layout

```
.
├── pom.xml
└── src
    └── main
        └── java
            └── de/neodefender/infoprojekt
                └── Main.java
```
