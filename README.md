# ADA 5 - GestorInventario

Actividad de Aprendizaje 5 de Construccion de Software (UADY, Facultad de Matematicas).

**Autor:** Luis Adrian Villanueva Valdivia

## Cambios en la version 1.1

### Defectos corregidos
1. **calcularPrecioFinal:** no validaba el porcentaje de descuento. Un descuento negativo
   subia el precio y uno mayor a 100 lo dejaba negativo. Ahora lanza
   `IllegalArgumentException` si el descuento no esta entre 0 y 100.
2. **hayStockSuficiente:** usaba `>` en lugar de `>=`, por lo que un pedido igual al stock
   disponible se rechazaba. Ahora se acepta.
3. **generarCodigoLote:** aceptaba numeros de lote 0 o negativos (por ejemplo `ABC--5`).
   Ahora lanza `IllegalArgumentException` si el numero es menor o igual a 0.

### Pruebas unitarias
Se agrego `GestorInventarioTest` (JUnit 5) en `src/test/java`, con pruebas en estructura
AAA que cubren casos normales y casos limite usando `assertEquals`, `assertTrue`,
`assertFalse`, `assertNull` y `assertThrows`.

### Documentacion
Se documento la clase y sus metodos publicos con Javadoc. La documentacion HTML esta en
la carpeta `docs/` (abrir `docs/index.html`).

## Estructura
```
src/main/java/GestorInventario.java      Codigo corregido y documentado
src/test/java/GestorInventarioTest.java  Pruebas unitarias
docs/                                    Javadoc en HTML
pom.xml                                  Configuracion de Maven con JUnit 5
```

## Como ejecutar las pruebas
```bash
mvn test
```

## Como regenerar la documentacion
```bash
javadoc -d docs -encoding UTF-8 -author -version src/main/java/GestorInventario.java
```
