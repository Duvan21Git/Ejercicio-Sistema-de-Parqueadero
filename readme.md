Ejercicio 5: Sistema de Parqueadero
Contexto
Un parqueadero debe registrar carros y calcular el valor a pagar según horas.

Modelos:

Carro: atributos placa, horaEntrada, horaSalida.
Servicios:

ParqueaderoServicio: registra carros, calcula horas estacionadas y total a pagar.
Tareas guiadas:

Crea la clase Carro.
Diseña ParqueaderoServicio para registrar entrada y salida.
Implementa un método que calcule el tiempo total y el costo.
Permite listar todos los carros registrados.
Pregunta clave:

¿Por qué el modelo Carro solo debe tener información y no calcular el costo de parqueo?


+--------------------+          +-------------------------+
|       Carro        |          |   ParqueaderoServicio   |
+--------------------+          +-------------------------+
| - placa: String    |          | - carros: List<Carro>   |
| - horaEntrada: int |          | - TARIFA_POR_HORA: int  |
| - horaSalida: int  |          +-------------------------+
+--------------------+          | + registrarEntrada()    |
| + getPlaca()       |<>--------| + registrarSalida()     |
| + getHoraEntrada() |          | + listarCarros()        |
| + getHoraSalida()  |          | - calcularHoras()       |
| + setHoraSalida()  |          | - calcularCosto()       |
+--------------------+          +-------------------------+
