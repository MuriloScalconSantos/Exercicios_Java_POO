public class TesteSensor {

public static void main(String[] args) {

    System.out.println("------Criando sensor------");
    SensorClimatico sensor = new SensorClimatico("SC-01");

    System.out.println("\n--- Leitura inicial ---");
    System.out.println("Identificador : " + sensor.getIdentificador());
    System.out.println("Temperatura   : " + sensor.getTemperaturaCelsius() + " °C");
    System.out.println("Operacional   : " + sensor.isOperacional());

    System.out.println("\n===== Teste 1: leitura dentro do intervalo válido =====");
    sensor.setTemperaturaCelsius(32.4);
    System.out.println("Temperatura   : " + sensor.getTemperaturaCelsius() + " °C  (esperado: 32.4)");

    System.out.println("\n===== Teste 2: valor abaixo do limite (-75.0 °C) =====");
    sensor.setTemperaturaCelsius(-75.0);
    System.out.println("Temperatura   : " + sensor.getTemperaturaCelsius() + " °C  (esperado: 32.4, inalterada)"); 

    System.out.println("\n===== Teste 3: valor acima do limite (85.0 °C) =====");
    sensor.setTemperaturaCelsius(85.0);
    System.out.println("Temperatura   : " + sensor.getTemperaturaCelsius() + " °C  (esperado: 32.4, inalterada)");

    System.out.println("\n===== Teste 4: limites exatos do intervalo (-50.0 e 60.0) =====");
    sensor.setTemperaturaCelsius(-50.0);
    System.out.println("Temperatura   : " + sensor.getTemperaturaCelsius() + " °C  (esperado: -50.0)");
    sensor.setTemperaturaCelsius(60.0);
    System.out.println("Temperatura   : " + sensor.getTemperaturaCelsius() + " °C  (esperado: 60.0)");

    System.out.println("\n===== Teste 5: proteção com o sensor desativado =====");
    sensor.desativarSensor();
    System.out.println("Operacional   : " + sensor.isOperacional());
    sensor.setTemperaturaCelsius(10.0);
    System.out.println("Temperatura   : " + sensor.getTemperaturaCelsius() + " °C  (esperado: 60.0, inalterada)");

    System.out.println("\n===== Teste 6: reativando o sensor =====");
    sensor.ativarSensor();
    System.out.println("Operacional   : " + sensor.isOperacional());
    sensor.setTemperaturaCelsius(21.7);
    System.out.println("Temperatura   : " + sensor.getTemperaturaCelsius() + " °C  (esperado: 21.7)");

    System.out.println("\n--- Estado final  ---");
    System.out.println("Identificador : " + sensor.getIdentificador());
    System.out.println("Temperatura   : " + sensor.getTemperaturaCelsius() + " °C");
    System.out.println("Operacional   : " + sensor.isOperacional());
}

}
