# TallerPaises

Aplicación Android desarrollada con Jetpack Compose que muestra una lista de países, permite agregar nuevos países y marcarlos como favoritos.

## Características

- Listado de países con tarjetas (`CountryCard`).
- Agregar nuevos países a la lista.
- Marcar/desmarcar países como favoritos.
- Pantalla dedicada para ver los países favoritos.
- Interfaz construida con Material 3 y Jetpack Compose.

## Tecnologías

- Kotlin
- Jetpack Compose (Material 3)
- Android SDK (mínimo 24, objetivo 36)
- Gradle (Kotlin DSL)

## Estructura del proyecto

```
app/
 └── src/
     ├── main/java/com/taller/paises/
     │   ├── TallerPaises.kt      # MainActivity y pantallas (lista y favoritos)
     │   └── ui/theme/            # Tema, colores y tipografía
     ├── test/                    # Pruebas unitarias
     └── androidTest/             # Pruebas instrumentadas
```

## Requisitos

- Android Studio (versión reciente)
- JDK 11
- SDK de Android 36

## Cómo ejecutar

1. Clona el repositorio.
2. Ábrelo en Android Studio.
3. Sincroniza el proyecto con Gradle.
4. Ejecuta la aplicación en un emulador o dispositivo físico.

También puedes compilarlo desde la línea de comandos:

```bash
./gradlew assembleDebug
```
