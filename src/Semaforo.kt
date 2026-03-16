import java.util.LinkedList
import java.util.Queue
import kotlin.concurrent.thread

fun main() {
    // Usando uma Fila (Queue) para representar os carros esperando
    val filaCarros: Queue<String> = LinkedList<String>()
    var semaforoAberto = false
    var carroId = 1

    println("--- Início da Simulação de Semáforo ---")

    // Thread para simular a chegada de carros a qualquer instante
    thread {
        while (true) {
            Thread.sleep((1000..3000).random().toLong()) // Carros chegam entre 1 e 3 segundos
            val nomeCarro = "Carro-$carroId"
            synchronized(filaCarros) {
                filaCarros.add(nomeCarro)
                println("[+] $nomeCarro chegou e entrou na fila. Total na fila: ${filaCarros.size}")
            }
            carroId++
        }
    }

    // Thread principal controla o estado do semáforo
    while (true) {
        // Semáforo FECHADO por 10 segundos
        semaforoAberto = false
        println("\n>>> SEMÁFORO FECHADO (Vermelho) - Aguarde 10s <<<")
        Thread.sleep(10000)

        // Semáforo ABERTO por 5 segundos
        semaforoAberto = true
        println("\n<<< SEMÁFORO ABERTO (Verde) - Passando carros por 5s >>>")
        
        val tempoAberto = System.currentTimeMillis()
        while (System.currentTimeMillis() - tempoAberto < 5000) {
            synchronized(filaCarros) {
                if (filaCarros.isNotEmpty()) {
                    val carroSaindo = filaCarros.poll()
                    println("[-] $carroSaindo passou pelo semáforo.")
                }
            }
            Thread.sleep(500) // Simula o tempo de um carro passar
        }
    }
}
