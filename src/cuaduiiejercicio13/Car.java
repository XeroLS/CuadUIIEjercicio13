/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuaduiiejercicio13;

/**
 *
 * @author hugoa
 */
public class Car {
    // Atributos (encapsulados)
    private String modelo;
    private int anio;
    private int velocidad;
    private boolean encendido;

    // Constructor
    public Car(String modelo, int anio) {
        this.modelo = modelo;
        this.anio = anio;
        this.velocidad = 0;
        this.encendido = false;
    }

    // Método para encender el automóvil
    public void encender() {
        if (!encendido) {
            encendido = true;
            System.out.println("🚗 El automóvil se ha encendido.");
        } else {
            System.out.println("⚠️ El automóvil ya estaba encendido.");
        }
    }

    // Método para apagar el automóvil
    public void apagar() {
        if (encendido) {
            if (velocidad == 0) {
                encendido = false;
                System.out.println("🛑 El automóvil se ha apagado.");
            } else {
                System.out.println("❌ No se puede apagar el automóvil en movimiento.");
            }
        } else {
            System.out.println("⚠️ El automóvil ya está apagado.");
        }
    }

    // Método para acelerar
    public void acelerar(int incremento) {
        if (encendido) {
            if (incremento > 0) {
                velocidad += incremento;
                System.out.println("🏎️ Acelerando... velocidad actual: " + velocidad + " km/h");
            } else {
                System.out.println("⚠️ El incremento debe ser positivo.");
            }
        } else {
            System.out.println("❌ No puedes acelerar, el automóvil está apagado.");
        }
    }

    // Método para frenar
    public void frenar(int decremento) {
        if (encendido) {
            if (decremento > 0) {
                velocidad -= decremento;
                if (velocidad < 0) velocidad = 0;
                System.out.println("🚦 Frenando... velocidad actual: " + velocidad + " km/h");
            } else {
                System.out.println("⚠️ El decremento debe ser positivo.");
            }
        } else {
            System.out.println("❌ No puedes frenar, el automóvil está apagado.");
        }
    }

    // Método para mostrar el estado del automóvil
    @Override
    public String toString() {
        return "Modelo: " + modelo +
               "\nAño: " + anio +
               "\nVelocidad: " + velocidad + " km/h" +
               "\nEstado: " + (encendido ? "Encendido" : "Apagado");
    }

    // Método imprimirEstado (pide el ejercicio)
    public void imprimirEstado() {
        System.out.println("-------------------------------");
        System.out.println(toString());
        System.out.println("-------------------------------");
    }
}
