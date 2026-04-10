# Inventario Maestro SQLite (MVVM)

### 1. Descripción del Proyecto
**Descripción:** Sistema de gestión de activos y control de stock diseñado para optimizar el flujo de inventarios en tiempo real. Resuelve el reto de la persistencia de datos local y la integridad de la información en entornos sin conectividad mediante el uso de Room Database. El sistema implementa una arquitectura reactiva (MVVM) y una interfaz de navegación híbrida (Drawer + Bottom Navigation) que facilita la consulta dinámica de productos, el cálculo automatizado del valor total del patrimonio y la gestión eficiente del ciclo de vida de los datos.

**Reto Técnico Resuelto:** Implementación de un sistema de persistencia local robusto con actualizaciones en tiempo real de la UI mediante LiveData, asegurando que el cálculo del valor del inventario y el filtrado de búsqueda sean instantáneos y precisos.

---

### 2. Tecnologías Utilizadas
*   **Lenguaje:** Kotlin
*   **Arquitectura:** MVVM (Model-View-ViewModel)
*   **Base de Datos:** Room SQLite (Persistencia local)
*   **UI Components:**
    *   Material Design 3 (Material Components)
    *   ViewBinding (Vinculación de vistas segura)
    *   DrawerLayout (Menú lateral de navegación)
    *   BottomNavigationView (Navegación inferior rápida)
    *   CoordinatorLayout & FloatingActionButton
*   **Gestión de Datos:** LiveData & ViewModel (Ciclo de vida consciente)
*   **Formatos:** NumberFormat (Localización de moneda ES-CO)

---

### 3. Características Principales
*   **CRUD Completo:** Registro, edición, visualización y eliminación de productos.
*   **Dashboard en Tiempo Real:** Visualización dinámica de la cantidad de productos y valor total del inventario.
*   **Navegación Híbrida:** Menú lateral para configuración y secciones administrativas, junto a una barra inferior para las vistas principales.
*   **Búsqueda Inteligente:** Sistema de filtrado en tiempo real mediante `SearchView`.
*   **Interfaz Adaptativa:** Diseño optimizado con componentes de Material Design para una experiencia de usuario fluida.

---

### 4. Estructura del Proyecto

text com.ivanbarajastech.inventariosqlite ├── data            # Entidades de Room y Base de Datos ├── viewmodel       # Lógica de negocio y gestión de estado ├── ui              # Adaptadores y componentes de interfaz └── MainActivity    # Controlador principal de navegación
---

### 5. Instalación y Uso
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/tuusuario/InventarioSQLiteApp.git
   ```
2. Abrir el proyecto en **Android Studio (Ladybug o superior)**.
3. Sincronizar Gradle para descargar las dependencias (Room, Material, Lifecycle).
4. Ejecutar en un emulador o dispositivo físico con Android 7.0 (API 24) o superior.

---

### 6. Enlaces de Interés
**Enlace al repositorio:** [Ver proyecto](https://github.com/tuusuario/InventarioSQLiteApp)  
**Demo / APK / Video:** [Ver demo](https://tuenlace.com)

---
**Desarrollado por:** Iván Barajas