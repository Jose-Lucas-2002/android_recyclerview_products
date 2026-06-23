# INFORME MEJORADO — CONTENIDO PARA CADA SECCIÓN

---

## 1. OBJETIVOS

### Objetivo general
Desarrollar una aplicación móvil nativa en Android Studio utilizando el componente RecyclerView junto con un Adapter personalizado y el patrón ViewHolder, para exhibir un catálogo de productos tecnológicos de forma ordenada, visualmente clara y con buen rendimiento al desplazarse por la lista.

### Objetivos específicos
- Comprender la estructura y funcionamiento del RecyclerView como contenedor eficiente de listas dinámicas en Android.
- Diseñar una clase de datos (Producto) que modele la información de cada elemento: nombre, identificador de imagen, categoría, descripción breve y precio.
- Crear un archivo de diseño XML personalizado (item_producto.xml) que defina la apariencia visual de cada tarjeta de producto dentro de la lista.
- Implementar un Adapter que vincule los datos de los productos con las vistas del RecyclerView, aplicando el patrón ViewHolder para optimizar el reciclaje de vistas.
- Configurar la actividad principal (MainActivity) para inicializar el RecyclerView, asignar el administrador de diseño lineal y conectar el adaptador.
- Verificar el funcionamiento de la aplicación en un emulador Android y documentar los resultados mediante capturas de pantalla como evidencia del trabajo realizado.

---

## 2. INTRODUCCIÓN

En el desarrollo de aplicaciones móviles, una de las tareas más frecuentes es presentar información en forma de listas. Ya sea para mostrar contactos, mensajes, productos o resultados de búsqueda, el usuario espera poder desplazarse por los datos de manera fluida y sin retardos. Android proporciona varias herramientas para lograr esto, y entre ellas destaca el componente RecyclerView, introducido como reemplazo moderno del ListView tradicional.

El RecyclerView se diferencia de sus antecesores por su capacidad de reciclar vistas. En lugar de crear un elemento visual nuevo para cada dato de la lista, el RecyclerView reutiliza las filas que ya no son visibles en pantalla y las vuelve a llenar con información nueva. Esto reduce significativamente el consumo de memoria y mejora la experiencia de navegación, especialmente cuando se manejan colecciones grandes o dinámicas.

Para que el RecyclerView funcione, necesita tres elementos principales: un administrador de diseño (LayoutManager) que decide cómo se ordenan las filas (vertical, horizontal o en cuadrícula), un adaptador (Adapter) que actúa como puente entre los datos y las vistas, y un patrón ViewHolder que almacena las referencias a los componentes visuales de cada fila para evitar búsquedas repetitivas.

En esta práctica se desarrolló una aplicación de catálogo de productos tecnológicos. Cada producto cuenta con un nombre, una imagen representativa, una categoría, una descripción breve y un precio. La aplicación muestra estos siete productos en una lista vertical desplazable, permitiendo al usuario visualizar la información de forma rápida y ordenada. A lo largo de este informe se detalla el proceso de construcción del proyecto, desde la configuración inicial hasta la ejecución en el emulador, incluyendo el código fuente y las capturas de pantalla correspondientes.

---

## 3. DESARROLLO DE LA PRÁCTICA

### 3.1 Creación del proyecto en Android Studio

El proyecto se inició creando una nueva aplicación en Android Studio con Kotlin como lenguaje de programación. Se eligió como nivel mínimo de API la versión 24 (Android 7.0) y como versión de destino la API 36, lo que permite aprovechar las características más recientes de la plataforma sin perder compatibilidad con dispositivos anteriores.

La estructura del proyecto se organizó separando claramente los archivos de interfaz (XML en la carpeta res/layout) de los archivos de lógica (Kotlin en el paquete com.example.catalogoproductos). Esta separación facilita el mantenimiento y la lectura del código.

Para la gestión de dependencias se utilizó el archivo libs.versions.toml, que centraliza las versiones de las bibliotecas utilizadas. Las dependencias principales incluyeron:
- AppCompat, para mantener la compatibilidad de la interfaz con versiones anteriores de Android.
- RecyclerView, para el componente de lista.
- Core KTX, que proporciona extensiones de Kotlin para el framework de Android.
- Lifecycle Runtime KTX, para manejar el ciclo de vida de la actividad.
- Compose Runtime, necesario para el plugin de compilación de Kotlin.

[INSERTAR CAPTURA DEL PROYECTO EN ANDROID STUDIO - PANEL IZQUIERDO CON ESTRUCTURA]

### 3.2 Configuración del RecyclerView en activity_main.xml

El archivo activity_main.xml define la pantalla principal de la aplicación. Se utilizó un LinearLayout como contenedor raíz, con orientación vertical y un fondo de color claro (#F4F7FB) que le da un aspecto limpio y profesional.

En la parte superior se colocó un TextView con el título "Catálogo de productos tecnológicos", con un tamaño de fuente de 22sp y color oscuro (#102A43) para lograr contraste y legibilidad.

Debajo del título se agregó el RecyclerView con el identificador recyclerProductos. El ancho se configuró para ocupar todo el espacio disponible (match_parent) y la altura se definió en 0dp con un peso de 1 (layout_weight), lo que hace que el RecyclerView ocupe todo el espacio restante debajo del título. Se añadió un padding inferior de 8dp para evitar que el último elemento quede pegado al borde.

```xml
<androidx.recyclerview.widget.RecyclerView
    android:id="@+id/recyclerProductos"
    android:layout_width="match_parent"
    android:layout_height="0dp"
    android:layout_weight="1"
    android:clipToPadding="false"
    android:paddingBottom="8dp" />
```

El atributo clipToPadding en false permite que el contenido se deslice debajo del padding, dando un efecto más natural al hacer scroll.

[INSERTAR CAPTURA DE activity_main.xml COMPLETO]

### 3.3 Creación de la clase Producto.kt

Para representar los datos de cada producto se definió una data class llamada Producto. Una data class en Kotlin genera automáticamente los métodos toString, equals, hashCode y copy, lo que resulta práctico para manejar objetos que solo transportan información.

La clase contiene cinco campos, cada uno con un propósito específico:

- nombre: almacena el nombre visible del producto (tipo String).
- imagenResId: guarda la referencia al recurso drawable que contiene el icono del producto (tipo Int, porque Android identifica los recursos mediante enteros).
- categoria: clasifica el producto dentro de un grupo como "Computadoras", "Accesorios" o "Almacenamiento" (tipo String).
- descripcion: proporciona una explicación breve de las características o el uso del producto (tipo String).
- precio: representa el valor numérico del producto, utilizando Float para permitir decimales (tipo Float).

```kotlin
data class Producto(
    val nombre: String,
    val imagenResId: Int,
    val categoria: String,
    val descripcion: String,
    val precio: Float
)
```

La decisión de incluir un campo de descripción, que no estaba en el ejemplo básico de la guía, responde a la intención de ofrecer una tarjeta de producto más completa e informativa, similar a lo que se encuentra en aplicaciones comerciales reales.

[INSERTAR CAPTURA DE Producto.kt]

### 3.4 Diseño del ítem item_producto.xml

El archivo item_producto.xml define cómo se ve cada elemento individual dentro de la lista. Se optó por un LinearLayout horizontal que contiene, de izquierda a derecha, la imagen del producto y un bloque vertical con los datos textuales.

La imagen se muestra en un ImageView con el identificador ivFoto, dimensionado a 78dp por 78dp. Se le aplicó un fondo redondeado mediante el drawable bg_icono_producto y un padding interno de 16dp para que el icono no quede pegado a los bordes del contenedor circular.

El bloque de texto es otro LinearLayout vertical que contiene cuatro TextView:
- tvNombreProducto: muestra el nombre en negrita y tamaño 18sp.
- tvCategoria: aparece debajo del nombre, en color azul grisáceo (#486581) y tamaño 14sp, también en negrita para diferenciarse de la descripción.
- tvDescripcion: texto más pequeño (13sp) y color más suave (#627D98) para no competir visualmente con el nombre.
- tvPrecio: se muestra en la parte inferior con un fondo de color (bg_precio) que le da apariencia de etiqueta o badge, texto blanco y negrita.

Todo el contenedor del ítem tiene un fondo definido por bg_item_producto, que simula una tarjeta con bordes redondeados y una ligera sombra (elevation: 2dp). Esto le da a la lista un aspecto moderno y organizado, similar al de las aplicaciones de compras o catálogos.

[INSERTAR CAPTURA DE item_producto.xml COMPLETO]

### 3.5 Creación del Adapter y uso del patrón ViewHolder

El ProductoAdapter es la clase que conecta la lista de objetos Producto con el RecyclerView. Hereda de RecyclerView.Adapter y se especializa usando el tipo ProductoViewHolder, que es una clase interna definida dentro del adaptador.

El ViewHolder, como indica el patrón, almacena las referencias a las vistas de cada fila para evitar llamar a findViewById repetidamente. En este caso, ProductoViewHolder contiene cinco propiedades: una para el ImageView (ivProducto) y cuatro para los TextView (tvNombreProducto, tvCategoria, tvDescripcion, tvPrecio). Estas referencias se obtienen una sola vez cuando se crea el ViewHolder, y luego se reutilizan cada vez que RecyclerView recicla esa fila.

El método onCreateViewHolder se encarga de inflar el archivo item_producto.xml para convertirlo en una vista manipulable. Recibe como parámetros el padre (parent) que es el RecyclerView, y el tipo de vista (viewType) que permite tener distintos diseños dentro de una misma lista, aunque en esta práctica solo se usa uno.

En onBindViewHolder se asignan los datos del producto correspondiente a la posición actual. Se utiliza setImageResource para colocar la imagen, y se asignan los textos directamente a las propiedades text de cada TextView. Para el precio se aplica formato con String.format, mostrando el símbolo de dólar y dos decimales ("$ %.2f"), lo que resulta más profesional que una conversión directa a String.

El método getItemCount simplemente devuelve el tamaño de la lista de productos, indicando al RecyclerView cuántas filas debe mostrar.

```kotlin
override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
    val producto = listaProductos[position]
    holder.ivProducto.setImageResource(producto.imagenResId)
    holder.tvNombreProducto.text = producto.nombre
    holder.tvCategoria.text = producto.categoria
    holder.tvDescripcion.text = producto.descripcion
    holder.tvPrecio.text = String.format(Locale.US, "$ %.2f", producto.precio)
}
```

[INSERTAR CAPTURA DE ProductoAdapter.kt COMPLETO]

### 3.6 Configuración de MainActivity.kt

La actividad principal se encarga de inicializar todos los componentes necesarios para que la lista funcione. Dentro del método onCreate, después de llamar a super.onCreate y establecer el layout con setContentView, se obtiene una referencia al RecyclerView mediante findViewById.

A continuación se construye la lista de productos. Para esta práctica se definieron siete productos tecnológicos, cada uno con su respectivo icono en la carpeta drawable, su categoría, una descripción funcional y un precio. Los productos seleccionados fueron:

1. Laptop Lenovo IdeaPad - Computadoras - $650.00
2. Mouse inalámbrico - Accesorios - $18.50
3. Teclado mecánico - Accesorios - $45.99
4. Audífonos Bluetooth - Audio - $32.75
5. Monitor 24 pulgadas - Pantallas - $155.00
6. Memoria USB 64GB - Almacenamiento - $12.00
7. Disco SSD 1TB - Almacenamiento - $89.99

Cada producto utiliza un drawable distinto (ic_laptop, ic_mouse, ic_keyboard, ic_headphones, ic_monitor, ic_usb, ic_ssd), todos en formato XML (vector drawable), lo que garantiza que se vean nítidos en cualquier tamaño de pantalla.

Una vez creada la lista, se asigna un LinearLayoutManager al RecyclerView para que los elementos se muestren en una columna vertical. Finalmente se crea una instancia de ProductoAdapter con la lista de productos y se asigna al RecyclerView mediante la propiedad adapter.

```kotlin
recyclerProductos.layoutManager = LinearLayoutManager(this)
recyclerProductos.adapter = ProductoAdapter(productos)
```

La aplicación no requiere permisos especiales ni configuraciones adicionales de manifiesto, ya que toda la lógica se ejecuta localmente en el dispositivo.

[INSERTAR CAPTURA DE MainActivity.kt COMPLETO]

---

## 4. RESULTADOS OBTENIDOS

Al ejecutar la aplicación en el emulador Pixel 5 con Android 15, se obtuvo una lista vertical completamente funcional que muestra los siete productos tecnológicos. Cada tarjeta de producto se presenta con el icono correspondiente a la izquierda, seguido del nombre en negrita, la categoría, la descripción y el precio con formato de moneda.

El desplazamiento por la lista es fluido y no presenta retardos ni saltos. Esto se debe principalmente a dos factores: el uso del RecyclerView que recicla las vistas fuera de pantalla, y la implementación del patrón ViewHolder que evita búsquedas redundantes de componentes visuales. Incluso al hacer scroll rápido de arriba a abajo y viceversa, la aplicación mantiene un rendimiento estable sin consumo excesivo de memoria.

El diseño visual de las tarjetas, con bordes redondeados, sombras suaves y colores coordinados, logra un acabado profesional que se asemeja a las interfaces de aplicaciones comerciales de catálogo. La combinación de fondos personalizados (bg_item_producto, bg_icono_producto, bg_precio) contribuye a que la lista no se vea plana ni genérica.

No se presentaron errores de compilación ni de ejecución. La aplicación se instaló correctamente en el emulador y respondió adecuadamente a la interacción del usuario.

[INSERTAR CAPTURA DEL RESULTADO FINAL EN EL EMULADOR]

---

## 5. CONCLUSIONES

- El RecyclerView demostró ser una herramienta eficiente para mostrar listas en Android. A diferencia de otros componentes como ListView, su mecanismo de reciclaje de vistas permite manejar colecciones de datos sin comprometer el rendimiento ni la memoria disponible.

- La implementación del Adapter como clase separada facilitó la organización del código. Separar la lógica de conexión entre datos y vista del contenido de la actividad principal hace que el proyecto sea más mantenible y fácil de modificar en el futuro.

- El patrón ViewHolder resultó clave para optimizar la aplicación. Almacenar las referencias de los componentes visuales evitó llamadas innecesarias a findViewById durante el scroll, lo que se tradujo en una experiencia de usuario más fluida.

- La clase Producto, implementada como data class, permitió manejar los datos de forma limpia y estructurada. Incluir cinco campos (nombre, imagen, categoría, descripción y precio) enriqueció la presentación de cada elemento y dio como resultado tarjetas más completas que las propuestas en el ejemplo básico.

- El uso de recursos drawable en formato vectorial (XML) garantizó que los iconos se visualizaran correctamente en diferentes tamaños de pantalla sin pérdida de calidad, lo cual es importante para mantener una interfaz consistente en diversos dispositivos.

- La aplicación desarrollada sienta una base sólida para proyectos futuros más complejos, como un catálogo de productos conectado a una base de datos local o remota, un carrito de compras, o un sistema de búsqueda y filtrado de productos por categoría.

---

## 6. EVIDENCIAS Y ENLACE DEL VIDEO GRUPAL

### Capturas de pantalla requeridas

| N.° | Captura | Descripción |
|-----|---------|-------------|
| 1 | Proyecto en Android Studio | Vista del panel izquierdo mostrando la estructura completa del proyecto: carpetas java, res, drawable, layout y archivos de configuración. |
| 2 | activity_main.xml | Código completo del layout principal donde se declara el RecyclerView con su identificador y el título de la pantalla. |
| 3 | Producto.kt | Clase de datos con los cinco campos: nombre, imagenResId, categoria, descripcion y precio. |
| 4 | item_producto.xml | Diseño visual del ítem de producto, con ImageView para la foto y cuatro TextView para la información textual. |
| 5 | ProductoAdapter.kt | Adaptador completo que incluye la clase ViewHolder anidada, los métodos onCreateViewHolder, onBindViewHolder y getItemCount. |
| 6 | MainActivity.kt | Actividad principal con la lista completa de los siete productos tecnológicos y la configuración del RecyclerView. |
| 7 | Emulador funcionando | Aplicación ejecutada en el emulador Pixel 5 mostrando la lista de productos con imágenes, nombres, categorías, descripciones y precios. |

### Enlace del video grupal

[PEGAR AQUÍ EL ENLACE DEL VIDEO GRUPAL EN LA NUBE]
