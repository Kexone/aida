# aida (AI Desktop Assistant)

A desktop application built with **Kotlin** and **Compose Multiplatform (Desktop)**. This is a starter/template project that renders a window with a clickable button — the classic "Hello, World!" starting point for this stack.


Pro zacatek byste se mel zamerit na hlubsi znalosti Kotlinu, zejména pak na:
1. **Kotlin coroutine**: coroutine jsou fundamentální koncept v Kotlinu, který umoñuje efektivní asynchronní programování. Rozumíte-li coroutine, muzete efektivneji spravovat
   vlákna a zvysovat výkon svého programu.
2. **Kotlin Flows**: Kotlin Flows je API pro zpracováni asynchronních datovych proudu. Je podobny jako RxJava, ale je integrovany primo do Kotlinu.
3. **Kotlin suspend functions**: suspend funkce jsou speciální typ funkce v Kotlinu, ktery umoznuje pozastavit a obnovit funkci bez blokování hlavního vlákna.
   Co se tyce Compose Multiplatform, muzete se zamërit na:
1. **Compose**: Compose je Ul framework od Google, který umoñuje vyváret uzivatelské rozhraní pro Android, Desktop a Web. Meli byste znát Compose API a umët vytváret Ul komponenty.
2. **Multiplatform**: Compose Multiplatform umoznuje sdílet kód mezi ruznymi platformami.
   Meli byste znát, jak pouzívat Compose Multiplatform k tvorbe aplikací, které bezí na více platformách.
   Pro zlepsení vasich znalosti doporucuji:
* **Kotlin dokumentace**: Etete oficiální dokumentaci Kotlinu, kde najdete detailni
  informace o coroutinech, Flows a suspend funkcich.
* **Compose dokumentace**: Ctete oficiáln dokumentaci Compose, kde najdete informace
  • Compose API a Multiplatformu.
* **Kotlin kursy**: Zkuste absolvovat nekteré online kursy nebo videa o Kotlinu a Compose, které vám pomohou lépe pochopit tyto technologie.
* **Praktické cvicení**: Praktické cvicení je nejlepsi zpusob, jak ziskat zkusenosti s Kotlinem
  a Compose. Vytvarejte malé aplikace nebo ukoly, aby si osvezili vase znalosti.
---

## Table of Contents

1. [What is this stack?](#1-what-is-this-stack)
2. [Tech versions used](#2-tech-versions-used)
3. [Project structure explained](#3-project-structure-explained)
4. [The source code explained line by line](#4-the-source-code-explained-line-by-line)
5. [How to run the app](#5-how-to-run-the-app)
6. [How to build a native installer](#6-how-to-build-a-native-installer)
7. [Common Gradle commands](#7-common-gradle-commands)
8. [Known issue in Main.kt](#8-known-issue-in-mainct)

---

## 1. What is this stack?

### Kotlin

Kotlin is a modern programming language created by JetBrains (the company behind IntelliJ IDEA). It runs on the **JVM** (Java Virtual Machine), meaning it compiles down to the same bytecode as Java and can use all Java libraries. However, Kotlin is more concise, safer (it avoids a lot of `null` crashes), and generally more pleasant to write than Java.

You do **not** need to know Java to learn Kotlin, but any Java knowledge transfers directly.

### Compose Multiplatform (Desktop)

**Jetpack Compose** was originally created by Google for building Android UIs. JetBrains took the same idea and extended it to work on Desktop (Windows, macOS, Linux), Web, and iOS — that extended version is called **Compose Multiplatform**.

This project targets **Desktop only** (you can tell because the build file uses `compose.desktop.currentOs`).

The core idea of Compose is **declarative UI**: instead of manually telling the program "create a button, then attach a click listener, then update a label", you describe **what the UI should look like** for a given state, and Compose figures out how to update the screen when the state changes.

### Gradle

**Gradle** is the build tool. Think of it as the "orchestrator" that:
- Downloads all the libraries (dependencies) your project needs
- Compiles your Kotlin source code
- Packages everything into a runnable app or installer

This project uses **Kotlin DSL** for Gradle configuration — that means the build files (`build.gradle.kts`, `settings.gradle.kts`) are written in Kotlin rather than the older Groovy language. You can spot a Kotlin DSL Gradle file by the `.kts` extension.

### IntelliJ IDEA

The `.idea/` folder and `.run/` folder are created by **IntelliJ IDEA**, JetBrains' IDE. This is the recommended (and by far the most popular) IDE for Kotlin development. The `.run/desktop.run.xml` file stores a pre-configured run configuration so you can launch the app with one click from inside IntelliJ.

---

## 2. Tech versions used

| Tool / Library        | Version  |
|-----------------------|----------|
| Kotlin                | 2.0.21   |
| Compose Multiplatform | 1.7.0    |
| Gradle                | 8.7      |
| JVM target            | system default (Java 17+ recommended) |

These versions are defined in `gradle.properties` and referenced in `settings.gradle.kts`.

---

## 3. Project structure explained

```
aida/
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar          # The Gradle Wrapper bootstrap binary
│       └── gradle-wrapper.properties   # Which Gradle version to download and use
├── src/
│   └── main/
│       └── kotlin/
│           └── Main.kt                 # ALL the app source code (just one file for now)
├── .idea/                              # IntelliJ IDEA project settings (auto-generated)
├── .run/
│   └── desktop.run.xml                 # Pre-configured "Run desktop" button in IntelliJ
├── build/                              # Compiled output — created by Gradle, never edit by hand
├── build.gradle.kts                    # Main build configuration: dependencies, plugins, packaging
├── settings.gradle.kts                 # Root settings: project name + plugin repositories
├── gradle.properties                   # Version numbers and JVM flags for Gradle
├── gradlew                             # Gradle Wrapper script for macOS/Linux
├── gradlew.bat                         # Gradle Wrapper script for Windows
└── .gitignore                          # Files Git should not track
```

### Key concept: the Gradle Wrapper (`gradlew` / `gradlew.bat`)

You should **always use `./gradlew`** instead of a globally installed `gradle` command. The wrapper script automatically downloads the exact Gradle version specified in `gradle-wrapper.properties` (8.7 in this project) and uses it. This ensures everyone working on the project uses the same Gradle version, no matter what is installed on their machine.

### Key concept: `build/`

Everything inside `build/` is generated by Gradle. You should never edit files there manually. If something looks broken, you can safely delete the entire `build/` folder and run `./gradlew build` again — it will be fully regenerated.

---

## 4. The source code explained line by line

The entire application lives in one file: `src/main/kotlin/Main.kt`.

```kotlin
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
```

These are **import statements** — they tell the Kotlin compiler which specific classes and functions from external libraries you want to use in this file. Every name you use in your code that is not defined in the same file must be imported.

- `androidx.compose.material.*` — the Material Design component library (standard look-and-feel components like buttons, text, themes).
- `androidx.compose.runtime.*` — the Compose runtime: state management and the `@Composable` annotation.
- `androidx.compose.ui.window.*` — desktop-specific window management.

---

```kotlin
@Composable
@Preview
fun App() {
```

- `fun` — declares a function in Kotlin.
- `@Composable` — this is an **annotation**. It tells the Compose compiler: "this function describes a piece of UI". Only functions marked `@Composable` can call other `@Composable` functions, and only they can use Compose state APIs like `remember`.
- `@Preview` — another annotation. It tells IntelliJ's Compose plugin to render a live visual preview of this function inside the IDE without running the full app. Very useful during development.

---

```kotlin
var text by remember { mutableStateOf("Hello, World!") }
```

This is the most important line to understand in Compose. It creates a **state variable**.

- `mutableStateOf("Hello, World!")` — creates a Compose state holder whose initial value is the string `"Hello, World!"`. When you change this value, Compose knows it needs to redraw the UI.
- `remember { ... }` — tells Compose to keep this state alive across recompositions (redraws). Without `remember`, every time the UI redraws, the variable would be reset to `"Hello, World!"`.
- `var text by` — the `by` keyword uses Kotlin's **property delegation**. It means you can read and write `text` directly (e.g., `text = "something"`) instead of using verbose getter/setter calls.
- `var` (not `val`) — because the value will change. In Kotlin, `val` means immutable (read-only) and `var` means mutable (can be reassigned).

---

```kotlin
MaterialTheme {
```

`MaterialTheme` is a Composable that provides **Material Design styling** (colors, typography, shapes) to all UI components nested inside it. It is a standard wrapper for any Material Design app.

---

```kotlin
Button(onClick = {
    text = "Hello, Desktop!"
}) {
    Text(text)
}
```

- `Button(onClick = { ... })` — renders a Material Design button. The `onClick` parameter accepts a **lambda** (an anonymous function) that runs when the button is clicked. Here it changes `text` to `"Hello, Desktop!"`.
- `Text(text)` — renders the current value of `text` as a label inside the button.

When `text` changes, Compose automatically **recomposes** (rerenders) only the parts of the UI that depend on it — in this case, the `Text` inside the button.

---

```kotlin
fun main() = application {
    Window(onCloseRequest = ::exitApplication) {
        App()
    }
}
```

- `fun main()` — the entry point of any Kotlin program. When you run the app, execution starts here.
- `= application { ... }` — `application` is a Compose Desktop function that starts the desktop application event loop. Everything inside it runs as your app. The `=` sign here is Kotlin shorthand for a single-expression function body (equivalent to writing `{ return application { ... } }`).
- `Window(onCloseRequest = ::exitApplication)` — creates the desktop window. `onCloseRequest` is called when the user clicks the red × button; `::exitApplication` is a **function reference** pointing to the `exitApplication` function provided by Compose, which shuts the app down cleanly.
- `App()` — calls the composable you defined above, rendering all your UI inside this window.

---

## 5. How to run the app

### Option A: From IntelliJ IDEA (recommended)

1. Open the project folder in IntelliJ IDEA.
2. Wait for Gradle to sync (a progress bar at the bottom of the IDE — this downloads all dependencies on the first run, which can take a minute or two).
3. In the top-right toolbar, select the **"desktop"** run configuration from the dropdown.
4. Click the green **Run** button (triangle icon), or press `Shift+F10`.

### Option B: From the terminal

Make sure you are in the project root directory (the folder containing `gradlew`), then run:

```bash
# macOS / Linux
./gradlew run

# Windows
gradlew.bat run
```

Gradle will compile the code and launch the desktop window.

### What you should see

A small window with a single button labelled **"Hello, World!"**. Click it and the label changes to **"Hello, Desktop!"**.

---

## 6. How to build a native installer

Compose Desktop can package your app into a native installer for the current operating system:

```bash
# macOS: produces a .dmg file
./gradlew packageDmg

# Windows: produces a .msi installer
./gradlew packageMsi

# Linux: produces a .deb package
./gradlew packageDeb
```

The output files are placed in `build/compose/binaries/`.

The installer settings (app name, version) are configured in `build.gradle.kts`:

```kotlin
nativeDistributions {
    targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
    packageName = "aida"
    packageVersion = "1.0.0"
}
```

> Note: You can only build the installer for the OS you are currently running on. You cannot build a `.msi` on a Mac, for example.

---

## 7. Common Gradle commands

| Command                  | What it does                                           |
|--------------------------|--------------------------------------------------------|
| `./gradlew run`          | Compile and launch the app                             |
| `./gradlew build`        | Compile and assemble the project (does not run it)     |
| `./gradlew clean`        | Delete the `build/` directory                          |
| `./gradlew tasks`        | List all available Gradle tasks for this project       |
| `./gradlew dependencies` | Print the full dependency tree                         |

---

## 8. Known issue in Main.kt

The current `Main.kt` contains two redundant import lines that should be removed:

```kotlin
import jdk.javadoc.internal.doclets.formats.html.markup.Text  // internal JDK class — wrong
import java.awt.Button                                          // AWT class — wrong
```

These conflict with the Compose `Text` and `Button` that are already imported at the top of the file. The app may fail to compile cleanly because of the ambiguity. Delete those two lines and use only the `androidx.compose.material.*` versions.
