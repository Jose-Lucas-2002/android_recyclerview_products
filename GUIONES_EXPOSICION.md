# GUIONES PARA EXPOSICIÓN — 4 INTEGRANTES
## Práctica: Listas y Adaptadores con RecyclerView
## Duración estimada total: 20-25 minutos

---

## 🟢 PERSONA 1 — Introducción, Objetivos y Conceptos Teóricos
**Duración: 5-6 minutos**
**Apoyo visual:** Pantalla del proyecto en Android Studio (estructura general)

### [Apertura]
Buenos días compañeros y tutor. Somos el grupo [NÚMERO] de la carrera de Ingeniería de Software. Hoy vamos a presentar nuestra práctica sobre Listas y Adaptadores en Android Studio, donde desarrollamos una aplicación de catálogo de productos tecnológicos usando RecyclerView.

Yo soy [NOMBRE] y voy a comenzar explicando los objetivos de la práctica y los conceptos teóricos detrás del RecyclerView.

### [Objetivos]
El objetivo general de esta práctica fue desarrollar una aplicación móvil nativa en Android Studio que muestre una lista de productos tecnológicos de manera ordenada, eficiente y visualmente clara. Para lograrlo, nos propusimos varios objetivos específicos: entender cómo funciona el componente RecyclerView, crear una clase de datos para representar los productos, diseñar un layout personalizado para cada elemento de la lista, implementar un adaptador que conecte los datos con la interfaz, y finalmente ejecutar la aplicación en el emulador para verificar su funcionamiento.

### [Qué es RecyclerView]
Antes de mostrar el código, hablemos un poco de teoría. RecyclerView es un componente de Android que se usa para mostrar listas de datos. Reemplazó al ListView tradicional y trajo varias mejoras importantes.

La idea principal del RecyclerView es que recicla las vistas. Imagínense que tienen un cuaderno con muchas hojas, pero solo pueden ver dos páginas a la vez. Cuando pasan a la siguiente página, en lugar de arrancar una hoja nueva, toman la hoja que ya leyeron y le escriben la nueva información. Eso es exactamente lo que hace RecyclerView: cuando un elemento de la lista sale de la pantalla, no se destruye, sino que se reutiliza para mostrar el siguiente elemento que va a entrar. Esto ahorra memoria y hace que el scroll sea mucho más fluido.

### [Patrón ViewHolder]
Para que esto funcione de manera eficiente, se usa el patrón ViewHolder. ¿Qué significa esto? Normalmente, cuando queremos modificar un texto o una imagen en pantalla, tenemos que usar findViewById para buscar ese componente dentro del layout. Eso está bien si lo hacemos una vez, pero si lo hacemos para cada elemento de la lista mientras el usuario hace scroll, el rendimiento se vuelve lento.

El ViewHolder resuelve este problema: cuando se crea una fila por primera vez, buscamos todos los componentes una sola vez y los guardamos en un objeto. Luego, cuando esa fila se recicla para mostrar otro producto, ya tenemos las referencias guardadas y no necesitamos buscarlas de nuevo. Es como si tuviéramos los controles de un carro ya a la mano, no tenemos que buscarlos cada vez que queremos prender el radio.

### [Estructura del proyecto]
Como ven en pantalla, el proyecto está organizado en Android Studio con la estructura típica. En la carpeta "app" tenemos dos grandes grupos: por un lado los archivos de interfaz en la carpeta "res", que son los archivos XML, y por otro lado los archivos de código Kotlin en la carpeta "java". Más adelante mis compañeros van a explicar cada archivo en detalle.

Les cedo la palabra a [NOMBRE PERSONA 2] que va a explicar los archivos de interfaz.

---

## 🟡 PERSONA 2 — activity_main.xml y item_producto.xml
**Duración: 5-6 minutos**
**Apoyo visual:** Mostrar activity_main.xml y item_producto.xml en Android Studio

### [Apertura]
Gracias [NOMBRE PERSONA 1]. Yo soy [NOMBRE] y voy a explicar los archivos de interfaz, específicamente activity_main.xml que es la pantalla principal, e item_producto.xml que es el diseño de cada tarjeta de producto.

### [activity_main.xml]
El archivo activity_main.xml define lo que el usuario ve cuando abre la aplicación. Nosotros usamos un LinearLayout como contenedor principal, con orientación vertical y un fondo de color gris claro, que es el #F4F7FB. Este color lo elegimos porque da una apariencia limpia y profesional, no cansa la vista.

En la parte superior tenemos un TextView con el texto "Catálogo de productos tecnológicos", en color oscuro y tamaño 22sp. Es el título de la aplicación y le indica al usuario de qué trata la pantalla.

Luego viene el componente más importante: el RecyclerView. Le pusimos el identificador "recyclerProductos" y lo configuramos para que ocupe todo el ancho de la pantalla. La altura la manejamos con layout_weight en 1, lo que significa que el RecyclerView va a ocupar todo el espacio que sobre después de mostrar el título. Esto es importante porque si la lista tiene muchos productos, el usuario va a poder hacer scroll sin problemas.

Un detalle técnico: usamos clipToPadding en false y un paddingBottom de 8dp. Esto hace que cuando el usuario llega al final de la lista, el último elemento no quede pegado al borde, sino que tenga un pequeño margen, y el efecto visual es más natural.

### [item_producto.xml — Diseño de cada tarjeta]
Ahora, el archivo item_producto.xml define cómo se ve cada producto dentro de la lista. Nosotros quisimos que cada tarjeta se viera como una tarjeta de presentación del producto, no simplemente una fila de texto.

El contenedor principal es un LinearLayout horizontal. ¿Por qué horizontal? Porque queremos la imagen a la izquierda y la información a la derecha. Este LinearLayout tiene un fondo que definimos en un archivo drawable llamado bg_item_producto, que le da bordes redondeados y una sombra sutil. Esto hace que cada producto parezca una tarjeta independiente.

Dentro de la tarjeta, lo primero que encontramos es un ImageView con id "ivFoto". Tiene un tamaño de 78 por 78 píxeles dependientes de la densidad, que es un tamaño adecuado para un icono de producto. Este ImageView tiene un fondo circular definido en bg_icono_producto, que le da ese efecto de círculo alrededor del icono.

Al lado derecho tenemos un LinearLayout vertical con cuatro TextView. El primero es "tvNombreProducto" que muestra el nombre en negrita y tamaño grande, 18sp. Luego viene "tvCategoria" que muestra la categoría, después "tvDescripcion" con una breve explicación del producto, y al final "tvPrecio" que tiene un fondo de color anaranjado con texto blanco, simulando una etiqueta de precio.

Los colores los sacamos de una paleta que combina tonos azules grisáceos para los textos y anaranjado para el precio. Esto le da unidad visual a la aplicación.

Muchos de estos detalles, como los bordes redondeados, las sombras y los fondos personalizados, no estaban en el ejemplo básico de la guía, pero los agregamos para que la aplicación tuviera un acabado más profesional.

Ahora le paso la palabra a [NOMBRE PERSONA 3] que va a explicar la clase Producto y el Adapter.

---

## 🔵 PERSONA 3 — Producto.kt y ProductoAdapter.kt
**Duración: 6-7 minutos**
**Apoyo visual:** Mostrar Producto.kt y ProductoAdapter.kt en Android Studio

### [Apertura]
Gracias [NOMBRE PERSONA 2]. Yo soy [NOMBRE] y voy a explicar dos archivos clave: la clase Producto que modela los datos, y el ProductoAdapter que conecta esos datos con la interfaz.

### [Producto.kt]
Empecemos con Producto.kt. Esta es una data class de Kotlin, que básicamente es una clase diseñada para almacenar datos. Kotlin las implementa de manera muy práctica porque automáticamente genera los métodos toString, equals y hashCode, entre otros.

Nuestra clase Producto tiene cinco campos. El primero es "nombre", de tipo String, que almacena el nombre visible del producto. El segundo es "imagenResId", de tipo Int. Este es un detalle importante: en Android, los recursos como las imágenes se identifican con números enteros, no con nombres de archivo. Cuando ponemos R.drawable.ic_laptop, Android lo convierte en un número. Por eso el tipo es Int.

Luego tenemos "categoria" y "descripcion", ambos String. La categoría nos permite agrupar productos, y la descripción da información adicional. Finalmente tenemos "precio", que es Float para permitir decimales.

Un punto que quiero destacar: la guía original solo pedía cuatro campos, sin descripción. Nosotros decidimos agregar la descripción porque en una aplicación real de catálogo o tienda, cada producto necesita una explicación breve. Esto hace que la tarjeta sea más informativa.

### [ProductoAdapter.kt]
Ahora pasemos al ProductoAdapter, que es el archivo más importante de la práctica. El Adapter es el puente entre los datos y el RecyclerView. Sin el Adapter, el RecyclerView no sabe qué mostrar.

El ProductoAdapter recibe una lista de objetos Producto en su constructor. Dentro de esta clase definimos una clase interna llamada ProductoViewHolder. ¿Por qué interna? Porque el ViewHolder solo existe dentro del contexto del Adapter, no tiene sentido usarlo en otro lugar.

El ViewHolder, como explicó mi compañero al inicio, guarda las referencias a las vistas. En el constructor del ViewHolder hacemos findViewById para cada componente: el ImageView y los cuatro TextView. Esto se ejecuta solo una vez por cada fila creada.

Luego tenemos tres métodos que todo Adapter debe implementar. El primero es onCreateViewHolder. Este método se llama cuando RecyclerView necesita crear una fila nueva. Aquí usamos LayoutInflater para convertir el archivo XML item_producto.xml en una vista de verdad, y luego creamos un ViewHolder nuevo con esa vista.

El segundo método es onBindViewHolder, y aquí es donde ocurre la magia. Este método recibe el ViewHolder que ya tenemos y la posición del elemento en la lista. Lo que hacemos es tomar el producto en esa posición y asignar sus valores a las vistas del ViewHolder. Usamos setImageResource para la imagen, y asignamos los textos directamente. Para el precio usamos String.format con el formato "$, dos decimales", así: "$ 650.00". Esto queda mucho más profesional que simplemente convertir el número a texto.

El tercer método es getItemCount, que simplemente devuelve el tamaño de la lista. RecyclerView necesita saber cuántos elementos va a mostrar para saber cuándo dejar de pedir datos.

Y así es como funciona el flujo completo: RecyclerView le pregunta al Adapter "¿cuántos elementos hay?", el Adapter responde, y luego RecyclerView va llamando a onCreateViewHolder y onBindViewHolder para cada elemento visible, reciclando las filas que salen de pantalla.

Le cedo la palabra a [NOMBRE PERSONA 4] que va a explicar el MainActivity, la ejecución y los resultados.

---

## 🔴 PERSONA 4 — MainActivity.kt, Ejecución, Resultados y Conclusiones
**Duración: 6-7 minutos**
**Apoyo visual:** MainActivity.kt, luego emulador funcionando

### [Apertura]
Gracias [NOMBRE PERSONA 3]. Yo soy [NOMBRE] y voy a explicar el MainActivity.kt, que es el archivo que orquesta todo, y luego vamos a ver la aplicación funcionando en el emulador.

### [MainActivity.kt]
MainActivity.kt es la actividad principal. Cuando la aplicación se abre, Android ejecuta el método onCreate. Ahí lo primero que hacemos es llamar a super.onCreate y luego a setContentView pasándole R.layout.activity_main. Esto le dice a Android "carga esta pantalla".

Luego obtenemos la referencia al RecyclerView usando findViewById con el id "recyclerProductos". Después creamos la lista de productos. Aquí definimos siete productos tecnológicos con sus respectivos datos.

Los productos que elegimos fueron: una laptop Lenovo IdeaPad para la categoría de computadoras, un mouse inalámbrico y un teclado mecánico para accesorios, audífonos Bluetooth para audio, un monitor de 24 pulgadas para pantallas, y una memoria USB de 64GB junto con un disco SSD de 1TB para almacenamiento.

Cada producto tiene su propio icono. En total usamos siete drawables distintos: ic_laptop, ic_mouse, ic_keyboard, ic_headphones, ic_monitor, ic_usb y ic_ssd. Todos son vectores en formato XML, lo que garantiza que se vean nítidos en cualquier tamaño de pantalla, desde un teléfono pequeño hasta una tablet.

Después de crear la lista, configuramos el RecyclerView. Primero le asignamos un LinearLayoutManager, que le dice al RecyclerView que los elementos se muestren en una columna vertical. Luego creamos una instancia de ProductoAdapter pasándole la lista de productos, y asignamos ese adaptador al RecyclerView.

### [Ejecución en el emulador]
Vamos a mostrar la aplicación funcionando. [AQUÍ EJECUTAR LA APP EN EL EMULADOR O MOSTRAR CAPTURA]

Como pueden ver, la aplicación muestra una lista vertical con los siete productos. Cada tarjeta tiene el icono del producto a la izquierda, y a la derecha el nombre en negrita, la categoría, la descripción y el precio en una etiqueta anaranjada.

Si hacemos scroll hacia abajo, la lista se desplaza de manera fluida. No hay saltos ni retardos. Esto es gracias al reciclaje de vistas del RecyclerView y al patrón ViewHolder que evita búsquedas repetitivas.

### [Resultados]
Los resultados fueron los esperados. La aplicación se compiló sin errores, se instaló correctamente en el emulador Pixel 5, y la interfaz se ve limpia y profesional. Los siete productos se muestran correctamente con sus imágenes y textos.

Algo importante es que probamos hacer scroll rápido varias veces y el rendimiento se mantuvo estable. Esto confirma que el RecyclerView está haciendo bien su trabajo de reciclar vistas.

### [Conclusiones]
Para cerrar, estas son las conclusiones principales del equipo:

Primero, RecyclerView demostró ser muy superior al ListView tradicional. Su capacidad de reciclar vistas hace que el consumo de memoria sea mucho menor, especialmente cuando se trabaja con listas grandes.

Segundo, el patrón ViewHolder no es solo una recomendación, es una necesidad. Sin él, cada llamada a findViewById en cada elemento mientras se hace scroll consumiría recursos innecesarios y la aplicación se sentiría lenta.

Tercero, la separación entre datos, interfaz y lógica de conexión hace que el proyecto sea fácil de mantener. Si en el futuro queremos agregar más campos al producto, solo modificamos la data class. Si queremos cambiar el diseño, solo tocamos el XML. Si queremos cambiar cómo se muestran los datos, solo modificamos el Adapter.

Cuarto, esta práctica nos sirvió para entender cómo funcionan por dentro las listas que vemos todos los días en aplicaciones como Mercado Libre, Amazon o cualquier app de compras. Detrás de esa lista hay un RecyclerView, un Adapter y un ViewHolder trabajando juntos.

Y finalmente, esta aplicación puede ser la base para proyectos más grandes. Podríamos agregar conexión a una base de datos, un carrito de compras, búsqueda por categoría, o conectarlo a una API REST.

### [Cierre]
Eso ha sido todo, muchas gracias por su atención. Como equipo, estamos satisfechos con el resultado de la práctica y con todo lo que aprendimos en el proceso. ¿Alguna pregunta?
