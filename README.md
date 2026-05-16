# Descripción General del Sistema

Este es un sistema de gestión de productos para e-commerce basado en consola, desarrollado en Java, que provee operaciones CRUD para administrar un catálogo de productos. El sistema utiliza un almacenamiento en memoria e incluye validación de entradas, excepciones personalizadas y una interfaz de usuario manejada por menús.

## Funcionalidad del Sistema

La aplicación ofrece las siguientes funcionalidades principales:

- **Gestión de Productos**: Operaciones CRUD completas (Crear, Leer, Actualizar, Eliminar) para los productos del catálogo.
- **Validación de Datos**: Valida los campos del producto (nombre, precio, stock, categoría) antes de persistirlos.
- **Entrada por Consola Segura**: Provee métodos de entrada con tipado seguro para enteros, doubles y strings, con manejo de errores.
- **Manejo de Excepciones**: Excepciones personalizadas para violaciones de reglas de negocio (producto no encontrado, stock inválido).
- **Carga de Datos de Prueba**: Carga automáticamente 5 productos de ejemplo al iniciar la aplicación.

## Organización de Carpetas

```text
backend/src/com/techlab/ecommerce/
├── Main.java                               # Punto de entrada y loop principal
├── model/
│   └── Producto.java                       # Entidad de dominio que representa un producto
├── service/
│   └── ProductoService.java                # Lógica de negocio y operaciones CRUD
├── ui/
│   └── MenuProducto.java                   # Interfaz de usuario basada en consola
├── util/
│   └── Validador.java                      # Validación de entradas y lectura segura por consola
└── exception/
    ├── ProductoNoEncontradoException.java  # Excepción para productos no encontrados
    └── StockInsuficienteException.java     # Excepción para valores de stock inválidos
```

## Componentes Principales

### Modelo de Dominio

`Producto` representa los ítems del catálogo con los campos: `id`, `nombre`, `precio`, `stock` y `categoria`.

### Capa de Servicio

`ProductoService` gestiona un `ArrayList<Producto>` en memoria como almacenamiento de datos e implementa todas las operaciones CRUD con generación automática de IDs mediante un contador estático.

### Interfaz de Usuario

`MenuProducto` provee un menú de consola con 6 opciones: agregar producto, listar productos, buscar por ID, actualizar producto, eliminar producto y salir.

## Patrones de Diseño

- **Repositorio en Memoria**: Usa `ArrayList<Producto>` para simular el almacenamiento en base de datos.
- **Utilidad de Validación**: Lógica de validación centralizada en la clase `Validador`.
- **Excepciones Personalizadas**: Excepciones específicas del dominio para el control de reglas de negocio.


## Próximas actualizaciones

- Pasar a trabajar con el framework Spring Boot.
- Agregar autocompletado con ventana desplegable al momento de ingresar categoría o nombre de producto.
