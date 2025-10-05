import Mamiferos.Ballena;
import Mamiferos.Ornitorrinco;
import Mamiferos.Oviparos;

public class App {
    public static void main(String[] args) throws Exception {
        Ornitorrinco ornitorrinco = new Ornitorrinco();
        Ballena ballena = new Ballena();

        System.out.println(ornitorrinco.amamantarCrias());
        System.out.println(ornitorrinco.ponerHuevos());
        System.out.println(ballena.amamantarCrias());
        System.out.println(ornitorrinco.inyectarVeneno());
    }
}
