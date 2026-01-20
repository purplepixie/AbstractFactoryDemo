public class Main {

    public static void main(String[] args) {

        Application textApp = new TextApplication();
        textApp.newDocument();
        textApp.openDocument();

        System.out.println();

        Application drawingApp = new DrawingApplication();
        drawingApp.newDocument();
    }
}
