import javax.xml.parsers.*;

public class ValidateDTD {
    public static void main(String[] args) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setValidating(true);

            DocumentBuilder builder = factory.newDocumentBuilder();

            builder.parse("books.xml");

            System.out.println("DTD Validation Successful");
        } catch (Exception e) {
            System.out.println("DTD Validation Failed");
            System.out.println(e.getMessage());
        }
    }
}