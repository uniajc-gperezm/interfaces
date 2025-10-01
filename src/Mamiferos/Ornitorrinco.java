package Mamiferos;

public class Ornitorrinco extends Mamifero implements Oviparos {
    
    @Override
    public String amamantarCrias() {
        return "El ornitorrinco amamanta a sus crías";
    }

    @Override
    public String ponerHuevos() {
        return "El ornitorrinco pone huevos";
    }


    
}
