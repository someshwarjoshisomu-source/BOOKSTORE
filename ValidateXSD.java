import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.*;
import java.io.File;

public class ValidateXSD {
    public static void main(String[] args) {
        try {
            File xml = new File("books.xml");
            File xsd = new File("bookstore.xsd");

            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(xsd);

            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(xml));

            System.out.println("XSD Validation Successful");
        } catch (Exception e) {
            System.out.println("XSD Validation Failed");
            System.out.println(e.getMessage());
        }
    }
}