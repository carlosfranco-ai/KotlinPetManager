# 🐾 KotlinPet Manager v1.0

**Asignatura:** Desarrollo de Aplicativos Móviles (EE053)  
**Modalidad:** Individual  
**Arquitectura:** MVVM (Model - ViewModel - View)  
**UI Framework:** Jetpack Compose con Material 3  

---

## 👨‍🎓 Información del Estudiante

- **Nombre Completo:** [Carlos Ariel Franco Cáceres]
- **Código de Estudiante:** [1088824007]

---

## 📝 Descripción del Proyecto

**KotlinPet Manager** es una aplicación móvil nativa desarrollada para Android en **Kotlin** utilizando **Jetpack Compose** y la arquitectura **MVVM**. La aplicación permite administrar de manera eficiente la lista de pacientes de una clínica veterinaria mediante un formulario interactivo y una lista dinámica en tiempo real.

### ✨ Características Principales

1. **Formulario de Registro Completo:**
   - Nombre del paciente.
   - Especie / Raza.
   - Edad en años (con validación de solo números enteros).
   - Contacto de emergencia del dueño.
   - Indicador de atención inmediata de **URGENCIA** (Checkbox).

2. **Validación y Manejo de Errores:**
   - Control de campos vacíos o datos inválidos.
   - Mensajes visuales retroalimentados al usuario (Material 3 Surface / Banner).
   - Botón para limpiar/resetear los campos del formulario.

3. **Lista Dinámica e Interactiva (LazyColumn):**
   - Tarjetas (`ElevatedCard`) con estilos adaptativos de Material 3.
   - Indicador visual diferenciado para casos de **URGENCIA** (rojo) frente a **Atención Normal** (azul).
   - Contador en tiempo real del número de pacientes registrados.
   - Opción para eliminar pacientes individuales de la lista.

---

## 🛠️ Arquitectura y Estructura del Código

El proyecto cumple estrictamente con el patrón **MVVM** dividiendo el código en los siguientes paquetes:

```text
com.example.kotlinpetmanager/
├── data/
│   └── model/
│       └── Paciente.kt          # Modelo de datos (data class Paciente)
├── viewmodel/
│   └── PacienteViewModel.kt     # Lógica de negocio, validación y gestión de estado (StateFlow)
└── ui/
    ├── theme/                   # Tema y colores de Material 3
    └── view/
        └── PacienteScreen.kt    # Interfaz gráfica reactiva en Jetpack Compose
```

---

## 📱 Capturas de Pantalla

| Pantalla Principal de la Aplicación |
| :---: |
![KotlinPet Manager Screen](docs/Captura%20de%20pantalla%202026-12-04%20182344.png) |

---

## 🚀 Requisitos para Ejecutar el Proyecto

- **Android Studio:** Ladybug (o superior) / 2026.x
- **Versión de Kotlin:** 2.x
- **SDK Mínimo:** Android 7.0 (API level 24)
- **SDK Objetivo:** Android 15 / API level 37
