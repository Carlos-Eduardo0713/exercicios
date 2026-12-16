package util;

public class ConversorMedidas {

    public static final double INCH = 2.54;     // em cm
    public static final double FEET = 12;    // em polegadas

    public static double pesParaPolegadas(double pes) {
        return pes * FEET;
    }

    public static double polegadasParaCentimetros(double polegadas) {
        return polegadas * INCH;
    }

    public static double pesParaCentimetros(double pes) {
        return polegadasParaCentimetros(pesParaPolegadas(pes));
    }


}
