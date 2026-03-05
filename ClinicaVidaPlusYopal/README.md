CLÍNICA VIDASPLUS

Nombre: Juliana YUrley Cardenas Guevara

DESCRIPCIÓN DEL PROYECTO

Este proyecto implementa un sistema básico de gestión para el área de urgencias de la clínica VidasPlus de Yopal.

Las estructuras implementadas que implemente aqui fueron:

1. Cola (Queue) usando LA lista enlazada simple
   Que la utilize para gestionar el orden de atención de los pacientes en urgencias.

2. Pila (Stack) usando nodos enlazados
   Que la utilize para almacenar el historial clínico de diagnósticos de cada paciente.

3. Árbol Binario de Búsqueda (BST)
   Que la utilize para organizar y buscar rápidamente información de los médicos de la clínica.

ESTRUCTURA DEL PROYECTO

El proyecto está organizado en tres paquetes principales los cuales son :

MODELO 
Que contiene las clases que representan las entidades del sistema.

Paciente.java
Representa como tal un paciente que ingresa al área de urgencias. Contiene información como documento, nombre, fecha de ingreso, nivel de triage y el motivo de consulta.

Diagnostico.java
Aqui como tal representa un diagnóstico médico dentro del historial clínico de un paciente.

Medico.java
Representa un médico de la clínica con atributos como lo son código, nombre, especialidad, turno y número de pacientes atendidos.

ESTRUCTURAS
Aqui contiene la implementación de las estructuras de datos.

NodoPaciente.java
Nodo lo utilize para la lista enlazada que implementa la cola de pacientes.

ColaPacientes.java
Implementación de una cola FIFO para gestionar el orden de atención en urgencias.

NodoDiagnostico.java
Nodo utilizado para implementar la pila del historial clínico.

PilaHistorial.java
Implementación de una pila LIFO para almacenar diagnósticos médicos.

NodoMedico.java
Nodo lo utilize en el árbol binario de búsqueda de médicos.

BST_Medicos.java
Aqui hize una implementación de un Árbol Binario de Búsqueda que permite insertar, buscar, eliminar y recorrer médicos.

SISTEMA
Contiene la clase principal del programa.

SistemaClinico.java
Es la clase principal que ejecuta el sistema y prueba el funcionamiento de todas las estructuras de datos.


FUNCIONAMIENTO DEL SISTEMA

1. Registro de pacientes
   Se registran varios pacientes en la cola de urgencias utilizando la estructura ColaPacientes.

2. Atención de pacientes
   Los pacientes se atienden en orden FIFO (First In First Out (primero en entrar , es el primer en slir)).
   El primer paciente que llega es el primero en ser atendido.

3. Historial clínico
   Cada paciente puede tener un historial de diagnósticos almacenado en una pila.
   El último diagnóstico registrado es el primero que se consulta.

4. Directorio de médicos
   Los médicos se almacenan en un Árbol Binario de Búsqueda ordenado por código, lo que permite realizar búsquedas eficientes.


INSTRUCCIONES DE EJECUCIÓN

1. Abrir el proyecto en visual studio code

3. Ejecutar la clase:

SistemaClinico.java

4. El programa mostrará en consola:

* Registro de pacientes
* Atención de pacientes
* Estado actual de la cola
* Operaciones con historial clínico
* Recorridos del árbol de médicos


CONCLUSIÓN

Este proyecto demuestra la aplicación práctica de estructuras de datos fundamentales como colas, pilas y árboles binarios de búsqueda para resolver problemas reales de gestión de información en un sistema clinico.
