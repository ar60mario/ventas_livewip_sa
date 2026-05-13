package ar.com.gmeventas.util;

public class Constantes {

    public static final int MAX_RESULTS = 20;

    // Constantes de archivos
    public static final String EXTENSION_EXCEL_1 = "xls";
//    public static final String EXTENSION_EXCEL_2 = "xlsx";
//    public static final String EXTENSION_EXCEL_3 = "xlsm";
//    public static final String EXTENSION_EXCEL_4 = "xlsb";
//    public static final String EXTENSION_EXCEL_5 = "xlm";
//    public static final String EXTENSION_EXCEL_6 = "xlsm";

    public static boolean isNumeric(String cadena) {
        try {
            Integer.parseInt(cadena);
            return true;
        } catch (NumberFormatException nfe) {
            return false;
        }
    }
}
