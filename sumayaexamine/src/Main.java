interface GraphicObject extends Cloneable {
    GraphicObject clone();
    void showInfo();
}

class Page implements GraphicObject {
    private String style;
    private String layout;

    public Page(String style, String layout) {
        this.style = style;
        this.layout = layout;
    }

    @Override
    public GraphicObject clone() {
        try {
            return (GraphicObject) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void showInfo() {
        System.out.println("Page with style: " + style + ", layout: " + layout);
    }

    public void setStyle(String style) { this.style = style; }
    public void setLayout(String layout) { this.layout = layout; }
}

public class Main {
    public static void main(String[] args) {
        Page originalPage = new Page("Dark Theme", "2 Columns");
        originalPage.showInfo();

        Page clonedPage = (Page) originalPage.clone();
        clonedPage.setLayout("3 Columns");
        clonedPage.showInfo();
    }
}