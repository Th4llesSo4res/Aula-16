import java.util.Random;

public class Documento {

    private final int id;
    private final String tipo;
    private final int paginas;

    private static final String[] TIPOS_PERMITIDOS = 
        {"PDF", "TXT", "JPG", "PNG", "DOCX", "XLSX"};

    public Documento(int idGerado) {
        this.id = idGerado;

        Random random = new Random();
        int indiceTipo = random.nextInt(TIPOS_PERMITIDOS.length);
        this.tipo = TIPOS_PERMITIDOS[indiceTipo];

        this.paginas = random.nextInt(100) + 1;
    }

    public int getId() {
        return id;
    }

    public int getPaginas() {
        return paginas;
    }

    @Override
    public String toString() {
        return String.format("[ID: %03d | Tipo: %s | Páginas: %d]", id, tipo, paginas);
    }
}