# Laberintos: BFS, DFS y Dijkstra

Programa en Java que resuelve laberintos con tres algoritmos de búsqueda y muestra 
el recorrido animado en la terminal.
El programa carga un laberinto desde un archivo de texto, lo traduce como grafo 
no dirigido y lo resuelve con DFS, BFS y Dijkstra. 

# Proyecto de Fundamentos de Computación III.
- Fecha de entrega: 28 de noviembre del 2026
- Versión de Java: 17 o superior (JDK)
- Dependencias: Ninguna para compilar y ejecutar. JUnit Jupiter 5.10.2 
- solo se utiliza para las pruebas (descarga con Maven).

  <img alt="Animación de BFS" height="350" src="docs/bfs.gif" width="500"/>
  <img alt="img_1.png" height="400" src="img_1.png" width="500"/>



### Autores

- Sebastian Gastelum (gadfaeds): Menu principal, y animacion de despliegue de laberinto.
- Camila Zazueta (CLLCZ): Modelo, lectura, validacion y aspecto gráfico de la solución del laberinto.
- Victor Izarraras (victorizarraras) : Implementación de algoritmos DFS, BFS, Dijsktra en la lógica del programa


## Características

- Algoritmos: BFS, DFS y Dijkstra
- Animación del recorrido en la terminal y en la interfaz gráfica.
- Estadísticas: longitud del camino, vértices visitados y tiempo 



## Cómo ejecutar

```bash
git clone https://github.com/CLLCZ/Laberintos-Fundamentos-de-Computacion3
cd Laberintos-Fundamentos-de-Computacion3
```

### Con Maven
```bash
mvn compile
java -cp target/classes laberinto.Main        
java -cp target/classes laberinto.MainGrafico   
```

### Sin Maven
```bash
javac -encoding UTF-8 -d out src/main/java/laberinto/*.java
java -cp out laberinto.Main
java -cp out laberinto.MainGrafico
```
## Formato del archivo de entrada

Cada línea del archivo es un renglón. El número de renglones y columnas se obtiene al leer
el archivo y puede variar (no tiene que ser cuadrado). El archivo contiene solo el laberinto.

| Carácter | Significado |
|---|---|
| `+` | Esquina o intersección de paredes |
| `-` | Pared horizontal |
| `\|` | Pared vertical |
| espacio | Posición transitable |
| `#` | Posición transitable (se trata como espacio) |
| `E` / `S` | Entrada y salida explícitas (opcionales) |
| `.` | Posición visitada |
| `@` | Vértice actual |
| `*` | Camino final |

Los espacios iniciales y finales de cada línea **se conservan** (no se usa `trim()` en las
líneas). Las tabulaciones no sustituyen espacios.

En el directorio [Ejemplos Laberintos](Ejemplos%20Laberintos) se encuentran 3 laberintos de distintos casos, pruebalos.

Es importante copiar y pegar la ruta del laberinto para poder utilizarlo, puedes ejecutarlo con el Absolute Path que se brinda al hacer click derecho 
en los archivos .txt de la carpeta Ejecutar Laberinto

Genera tus propios laberintos: https://www.delorie.com/game-room/mazes/genmaze.cgi

## Menú

```
1. Cargar laberinto
2. Resolver con DFS
3. Resolver con BFS
4. Resolver con Dijkstra (camino más corto)
5. Mostrar las tres soluciones
6. Salir
```

- El menú se repite hasta elegir 6. Una opción inválida muestra un error y permite reintentar.
- Las opciones 2 a 5 requieren un laberinto cargado.
- Si una carga falla, se explica el motivo y se conserva el laberinto anterior.
- Al cargar un laberinto nuevo se descartan los resultados anteriores.
- Las opciones 2, 3 y 4 animan la exploración. La opción 5 muestra las tres soluciones sin
  animación, con nombre, laberinto con el camino marcado (o aviso de que no hay solución),
  vértices visitados, longitud en movimientos y tiempo.

## Uso de inteligencia artificial

- **Anthropic, Claude (Versión Sonnet):** apoyo en el entendimiento y el diseño de algunas clases y revisión de código.
- **DeepSeek, DeepSeek (Versión V3):** apoyo en el entendimiento de las instrucciones, en división de las tareas y en la realización de estas. 

## Flujo de trabajo

Issues para repartir tareas, pull requests con revisión del
compañero antes de integrar, y commits descriptivos. El historial refleja las aportaciones
de cada integrante.

## Extras implementados
Interfaz gráfica con Swing (selector de archivos, animación con pausa configurable, pestañas para las tres soluciones, desplazamiento para laberintos grandes).
Tiempos de búsqueda con System.nanoTime(), mostrados en milisegundos.
Este README.