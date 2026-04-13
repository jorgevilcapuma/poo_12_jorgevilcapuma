package vallegrandeledu.pe.sistematrasporte.model;

public class Vehicular {

    private String tipo;
    private String marca;
    private String modelo;

    public Vehicular(String tipo, String marca, String modelo) {
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getTipo() { return tipo; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }

    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }
}