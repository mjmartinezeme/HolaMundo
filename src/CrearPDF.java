
import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Paragraph;
import java.io.FileOutputStream;

public class CrearPDF {
    public void añadirTexto() throws Exception {
        Document document = new Document();
        String parrafo = "Este ejercicio me ha costado muchísimo de hacer. "
                + "Y ahora resulta que el profesor, dice, que la semana que viene se complica la cosa, "
                + "mátame camión.";
        PdfWriter.getInstance(document, new FileOutputStream("ejercicio1.pdf"));
        document.open();
        document.add(new Paragraph(parrafo));
        document.close();
    }

    public static void main(String args[]) {
        try {
            CrearPDF p = new CrearPDF();
            p.añadirTexto();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}