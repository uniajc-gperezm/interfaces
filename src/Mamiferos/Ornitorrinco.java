package Mamiferos;

public class Ornitorrinco extends Mamifero implements Oviparos, Venonoso { //hereda de mamifero e implementa la interfaz oviparos
    
    @Override
    public String amamantarCrias() {
        return "El ornitorrinco amamanta a sus crías";
    }

    @Override
    public String ponerHuevos() {
        return "El ornitorrinco pone huevos";
    }

    @Override
    public String inyectarVeneno() {
        return "El ornitorrinco inyecta veneno";
    }

    
}
