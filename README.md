Método A: filtrarYOrdenarEmpleados

Implementación utilizada: TreeSet<Empleado> con un Comparator<Empleado> definido como expresión lambda y guardado en una variable antes de instanciar el set.

Explicación: El comparador ordena los empleados por puntajeDesempeno de forma descendente (el mejor puntaje primero), usando Double.compare(e2..., e1...) para invertir el orden natural. Si dos empleados tienen el mismo puntaje, se desempata por nombre en orden alfabético ascendente. La unicidad (para decidir si dos empleados son "el mismo" y por tanto se descarta uno) se valida por la combinación de código y puntaje, no solo por código — así, si el mismo empleado aparece con evaluaciones distintas, ambos registros se conservan porque representan información diferente. El método filtra los empleados con puntajeDesempeno >= puntajeMinimo y no imprime nada dentro de sí mismo; la impresión se delega a App.java.

Método B: agruparEmpleadosPorDesempeno

Implementación utilizada: Map<String, Set<Empleado>> respaldado por TreeMap (para que las categorías salgan ordenadas alfabéticamente) y cada valor es un TreeSet<Empleado> con un comparador propio, ordenado por nombre.

Explicación: Cada empleado se clasifica en EXCELENTE (puntaje >= 85), ACEPTABLE (60-84.99) o DEFICIENTE (< 60). La deduplicación y el orden dentro de cada grupo los maneja automáticamente el TreeSet mediante .add() — no se usa ningún bucle manual para verificar si un empleado ya existe en el set, evitando así el error de ConcurrentModificationException que se produce al modificar una colección mientras se recorre con for-each.

Estructura de datos

Los datos de prueba se separaron en data/EmpleadoData.java, una clase final con constructor privado y un método static que retorna la lista de empleados, siguiendo el mismo patrón que ProjectData — separar los datos de prueba de la lógica de ejecución en App.java.
