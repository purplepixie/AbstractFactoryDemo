public class DrawingDocument implements Document {

    @Override
    public void open() {
        System.out.println("Opening drawing document");
    }

    @Override
    public void close() {
        System.out.println("Closing drawing document");
    }

    @Override
    public void save() {
        System.out.println("Saving drawing document");
    }
}
