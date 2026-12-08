
# Aprendizaje — Mini Spring Boot Task

## 1. Listado y creación de tareas en V1

Se implementó el controlador `TaskControllerV1`, con la ruta `/v1/tasks`.

- `GET /v1/tasks` devuelve el listado de tareas.
- `POST /v1/tasks` crea una tarea a partir de `CreateTaskDTO`.
- Las tareas nuevas tienen el atributo `done` a `false`.

Se realizaron pruebas con MockMvc para comprobar el listado y la creación.

## 2. Consulta de tareas por ID

Se implementó `GET /v1/tasks/{id}`.

La prueba comprueba que se devuelve la tarea cuando existe y que se responde con `404 Not Found` cuando no se encuentra.

Inicialmente se utilizó el repositorio en memoria `InMemoryTaskRepository`.
Tras la revisión, el controlador delega estas operaciones en `TaskService`,
que trabaja con el repositorio persistente de Spring Data JPA.

## 3. Normalización del título mediante TDD

Se creó el test `createStripsTitleEdges()` para comprobar que, al crear una tarea con el título `"  Repasar Spring Boot  "`, se eliminan los espacios del principio y del final.

Inicialmente, el servicio guardaba el título sin normalizar, por lo que la prueba fallaba.

Se modificó `TaskService` para utilizar `strip()` antes de guardar la tarea. Después, los tests pasaron correctamente.

También se creó `createPreservesSpacesBetweenWords()` para comprobar que se mantienen los espacios interiores del título.

## 4. Creación de tareas en V2

Se implementó `TaskControllerV2`, con la ruta `POST /v2/tasks`.

La respuesta utiliza el estado `201 Created` e incluye la cabecera `Location`, que indica la ruta de la tarea creada.

La prueba `createsTaskWith201AndLocation()` comprueba el estado HTTP, la cabecera `Location`, el identificador, el título y el valor inicial de `done`.

## 5. Persistencia JPA y ajustes de la revisión

Se conectó `TaskRepository` con `JpaRepository<Task, Long>` y se eliminó la
implementación en memoria. `TaskService` convierte la entidad persistida `Task`
al modelo de respuesta `SimpleTask`, y centraliza el listado, la consulta y la
creación para que los controladores no accedan directamente al repositorio.

La creación en V1 responde `201 Created` e incluye `Location`, igual que el
contrato aplicado en V2. Se añadió una prueba `@DataJpaTest` que guarda y recupera
una tarea en H2, además de aislar los datos de las pruebas de los controladores.

## 6. Verificación final

Se ejecutó el comando:

`.\mvnw.cmd test`

El resultado fue `BUILD SUCCESS`: 10 pruebas ejecutadas, sin fallos, errores ni
pruebas omitidas.

## 7. Asistencia de IA

En esta iteración se utilizó ChatGPT como apoyo para revisar la retroalimentación
del profesor y contrastarla con el código existente. En concreto, ayudó a localizar
la diferencia entre el contrato de creación (`201 Created`) y la respuesta V1,
la dependencia del repositorio en memoria y el acceso al repositorio desde el
controlador, así como la falta de una prueba específica de persistencia JPA.

También se usó como apoyo para proponer cambios en el servicio, los controladores
y las pruebas. Las propuestas se adaptaron al código del proyecto y se verificaron
ejecutando la suite de Maven. La IA se utilizó como herramienta de consulta y
revisión; no sustituye la comprensión ni la responsabilidad del autor sobre el
código entregado.
