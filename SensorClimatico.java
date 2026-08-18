public class SensorClimatico {

    private String identificador;
    private double temperaturaCelsius;
    private boolean operacional;

    public SensorClimatico(String identificador){
        this.identificador = identificador;
        this.temperaturaCelsius = 20.0;
        this.operacional = true;
    }

    //Metodos Getters
    public String getIdentificador(){
        return this.identificador;
    }

    public double getTemperaturaCelsius(){
        return this.temperaturaCelsius;
    } 

    public boolean isOperacional(){
        return this.operacional;
    }

    //Mutador
    public void setTemperaturaCelsius(double novaTemperatura){
        if(!this.operacional){
            System.out.println("ALERTA: sensor" + this.identificador
                + "\" esta desativado. Leitura de temperatura nao foi alterada");
            return;
        }

        if(novaTemperatura < -50.0 || novaTemperatura > 60.0){
            System.out.println("ALERTA: valor " + novaTemperatura
                + "°C fora do intervalo operacional (-50.0 °C a 60.0 °C)."
                + "Leitura de temperatura não foi alterada.");
                return;
        }
        
        this.temperaturaCelsius = novaTemperatura;
    }

    //metodos de controle
    public void desativarSensor(){
        this.operacional = false;
    }

    public void ativarSensor(){
        this.operacional = true;
    }
}
