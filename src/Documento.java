

public class Documento {

    private String nombre;
    private String apellido1;
    private String apellido2;
    private String tipoDocumento;

    public static Documento[] documentos;

    public Documento(String apellido1,
                     String apellido2,
                     String nombre,
                     String tipoDocumento) {

        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.tipoDocumento = tipoDocumento;
    }

    public String getNombreCompleto() {

        return apellido1 + " " + apellido2 + " " + nombre;
    }

    public String getTipoDocumento() {

        return tipoDocumento;
    }

    private static boolean esMayor(Documento d1,
                                   Documento d2,
                                   int criterio) {

        if (criterio == 0) {

            return d1.getNombreCompleto()
                    .compareTo(d2.getNombreCompleto()) > 0;

        } else {

            return d1.getTipoDocumento()
                    .compareTo(d2.getTipoDocumento()) > 0;
        }
    }

   

    public static void ordenarInsercion(int criterio) {

        for (int i = 1;
             i < documentos.length;
             i++) {

            Documento actual = documentos[i];

            int j = i - 1;

            while (j >= 0 &&
                    esMayor(documentos[j],
                            actual,
                            criterio)) {

                documentos[j + 1] = documentos[j];

                j--;
            }

            documentos[j + 1] = actual;
        }
    }
}