# M5_AE2 - Ciclo de Vida de Componentes Android

Aplicación Android en Kotlin que implementa un contador con:
- `MainActivity` (muestra el valor y botones `Incrementar` / `Decrementar`)
- `CounterFragment` (muestra el mismo valor del contador)
- persistencia de estado usando ciclo de vida (`onSaveInstanceState` y `onRestoreInstanceState`)
- comunicación Activity -> Fragment usando `Bundle`

## Objetivo del ejercicio

Cumplir el desafío del módulo:
- actualizar contador en actividad principal y fragmento al presionar botones
- mantener el valor al recrear la actividad (por ejemplo, rotación de pantalla)
- integrar fragmentos de forma modular en la UI

## Tecnologías

- Kotlin
- Android SDK (minSdk 30, targetSdk 36)
- AndroidX AppCompat + Fragment
- Material Components
- Gradle Wrapper

## Estructura del proyecto

```text
app/src/main/
├─ java/com/talento/ciclodevidadecomponentesandroid/
│  ├─ MainActivity.kt
│  └─ CounterFragment.kt
├─ res/layout/
│  ├─ activity_main.xml
│  └─ fragment_counter.xml
├─ res/values/
│  └─ strings.xml
└─ AndroidManifest.xml
```

## Lógica implementada

### 1) `MainActivity`

- Declara `counter` como estado principal.
- Inicializa UI (`TextView` y botones).
- Crea/inserta `CounterFragment` por `FragmentTransaction`.
- Maneja eventos:
  - `Incrementar` => `counter++`
  - `Decrementar` => `counter--`
- En cada cambio:
  - actualiza `TextView` de la actividad
  - envía el valor al fragmento usando un `Bundle`
- Ciclo de vida:
  - guarda estado en `onSaveInstanceState`
  - recupera estado en `onRestoreInstanceState`

### 2) `CounterFragment`

- Recibe valor inicial por `arguments` (`Bundle`).
- Muestra el contador en su propio `TextView`.
- Expone `updateCounter(bundle: Bundle)` para recibir actualizaciones desde la actividad.
- También guarda su estado en `onSaveInstanceState`.

## Flujo esperado de uso

1. Abrir la app.
2. Ver valor inicial `0` en `MainActivity` y `CounterFragment`.
3. Presionar `Incrementar` / `Decrementar`.
4. Ver el mismo valor reflejado en ambas vistas.
5. Rotar pantalla o recrear actividad.
6. Confirmar que el valor se mantiene.

## Compilación local

Desde la raíz del proyecto:

```powershell
.\gradlew.bat clean assembleDebug
```

APK generado:

```text
app\build\outputs\apk\debug\app-debug.apk
```

## Instalación en dispositivo real (ADB)

Comandos utilizados:

```powershell
adb devices
adb install -r app\build\outputs\apk\debug\app-debug.apk
adb shell am start -n com.talento.ciclodevidadecomponentesandroid/.MainActivity
```

## Validación con Logcat

Filtrado recomendado:

```powershell
adb logcat -d | Select-String "MainActivity|CounterFragment"
```

Eventos esperados:
- `MainActivity`: `onCreate`, `onStart`, `onResume`, `onSaveInstanceState`, `onRestoreInstanceState`
- `CounterFragment`: `onCreate`, `updateCounter`
- trazas de actualización de contador al presionar botones

## Criterios de aceptación cubiertos

- [x] Proyecto en Kotlin
- [x] `MainActivity` + `CounterFragment`
- [x] Botones para incrementar/decrementar
- [x] Contador visible en actividad y fragmento
- [x] Comunicación por `Bundle`
- [x] Persistencia de estado por ciclo de vida
- [x] Fragmento agregado por `FragmentTransaction`

## Validación ejecutada (04 de marzo de 2026)

- Dispositivo detectado por ADB: `ZT322BT2LV`
- Compilación: `.\gradlew.bat clean assembleDebug` -> `BUILD SUCCESSFUL`
- Instalación: `adb install -r ...\app-debug.apk` -> `Success`
- Ejecución: `adb shell am start -n com.talento.ciclodevidadecomponentesandroid/.MainActivity`
- Prueba funcional por ADB:
  - taps en `Incrementar`, `Incrementar`, `Decrementar`
  - resultado esperado/final observado: contador en `1` en actividad y fragmento
- Prueba de ciclo de vida:
  - recreación de actividad por cambio de orientación
  - `logcat` muestra `onSaveInstanceState: counter=1` y luego `onRestoreInstanceState: counter=1`
  - valor persistido correctamente en ambos `TextView`
