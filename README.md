# Gestión de Productos — Aplicación Java CLI

Aplicación de consola en Java para administrar un catálogo de productos, con soporte para alta, listado, búsqueda, actualización y eliminación.

---

## Descripción

La aplicación expone un menú interactivo por consola respaldado por una capa de servicios en memoria. Al iniciar, se cargan productos de prueba automáticamente desde `Main` para facilitar la exploración manual del sistema.

---

## Estructura del proyecto

```
src/com/manuv/entrega/
├── Main.java
├── model/
│   └── Product.java
├── service/
│   └── ProductService.java
├── ui/
│   └── Menu.java
├── util/
│   └── Validator.java
└── exception/
    ├── ProductNotFoundException.java
    └── InsufficientStockException.java
```

---

## Requisitos

- JDK 11 o superior
- Sistema operativo: Windows, Linux o macOS

---

## Compilar y ejecutar

### 1. Compilar

```powershell
javac -d bin -sourcepath src src/com/manuv/entrega/Main.java
```

### 2. Ejecutar

```powershell
java -cp bin com.manuv.entrega.Main
```

---

## Uso

Al iniciar, se mostrará el mensaje `Test products successfully loaded.` seguido del menú principal:

```
1) Agregar producto
2) Listar productos
3) Buscar producto por ID
4) Actualizar producto
5) Eliminar producto
6) Salir
```

Cada opción guía al usuario mediante prompts en consola. Las entradas son validadas por `Validator` y los errores se manejan con excepciones específicas:

| Excepción | Descripción |
|---|---|
| `ProductNotFoundException` | Se lanza cuando no se encuentra un producto por ID |
| `InsufficientStockException` | Se lanza cuando el stock disponible es insuficiente |

---

## Próximos pasos

- [ ] Persistencia en archivo o base de datos (actualmente todo está en memoria)
- [ ] Búsqueda por nombre y filtrado por categoría
- [ ] Pruebas unitarias para `ProductService` y `Validator`
- [ ] Internacionalización (i18n) de mensajes de consola