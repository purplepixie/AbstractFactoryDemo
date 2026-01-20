import java.util.ArrayList;
import java.util.List;

public abstract class Application {

    private final List<Document> documents = new ArrayList<>();

    // Template-style operation
    public void newDocument() {
        Document doc = createDocument();   // Factory Method
        documents.add(doc);
        doc.open();
    }

    public void openDocument() {
        Document doc = createDocument();   // Factory Method
        documents.add(doc);
        doc.open();
    }

    // The factory method
    protected abstract Document createDocument();
}
