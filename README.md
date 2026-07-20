# 1. Modelos del Dominio (model)

Representan las tablas de la base de datos y cómo se relacionan los datos entre sí:

- **Categoria y Producto:** Un producto pertenece a una categoría (`@ManyToOne`). En la entidad `Producto` se definen atributos como nombre, precio, stock, imagen URL y las validaciones correspondientes para garantizar que los precios o stocks no sean negativos.

- **Carrito y CarritoProducto:** Para manejar el carrito de compras no usamos una relación `@ManyToMany` directa. En su lugar, creamos la entidad intermedia `CarritoProducto`, lo que nos permite guardar un atributo propio de la relación: la cantidad de cada producto agregado.

# 2. Repositorios (repository)

Extienden de `JpaRepository` para abstraer todas las consultas a la base de datos sin escribir SQL manual:

- **ProductoRepository:** Incluye métodos derivados como `findByNombreContaining` para buscar productos por coincidencias parciales en el nombre, y `findByCategoriaNombreContainingIgnoreCase` para filtrar por nombre de categoría de forma insensible a mayúsculas o minúsculas.

- **CarritoProductoRepository:** Expone el método `findByCarritoAndProducto`, esencial para consultar si un artículo ya existe dentro de un carrito específico antes de agregarlo.

# 3. Servicios y Lógica de Negocio (service)

Contienen las reglas de negocio del ecommerce y coordinan las operaciones entre repositorios:

- **ProductoService y CategoriaService:** Implementan el flujo CRUD completo, búsquedas personalizadas y validaciones iniciales (como verificar que el nombre de una categoría no sea nulo ni esté en blanco antes de guardarla o actualizarla).

- **CarritoService (Gestión de Stock e Inventario):** Es el corazón de la interacción entre el cliente y los productos. Cuando un usuario agrega un producto a un carrito:

  1. Verifica que el producto exista y que tenga stock disponible (`> 0`). Si no hay stock, detiene el proceso lanzando una excepción.
  2. Consulta si el producto ya está en el carrito (`findByCarritoAndProducto`). Si ya está, incrementa su cantidad; si no, crea una nueva fila en `CarritoProducto`.
  3. Descuenta automáticamente **1 unidad** del stock del producto y persiste la actualización en la base de datos.
  4. Permite vaciar el carrito (`clear()`) o eliminarlo completamente por su ID.

# 4. Controladores y Manejo de Excepciones (controller & exception)

- **Controladores REST:** Exponen los endpoints HTTP para realizar las peticiones de categorías, productos y carritos de compra.

- **Manejo de Errores:** En lugar de lanzar errores genéricos o fallar con errores internos del servidor, el sistema utiliza excepciones personalizadas (como `ProductoNoEncontradoException`, `CategoriaNoEncontradaException`, `CarritoNoEncontradoException` o `StockInsuficienteException`, etc). 
