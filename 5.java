class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }

    void erase() {
        System.out.println("Erasing a shape");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing circle");
    }

    void erase() {
        System.out.println("Erasing circle");
    }
}

class Triangle extends Shape {
    void draw() {
        System.out.println("Drawing Triangle");
    }

    void erase() {
        System.out.println("Erasing Triangle");
    }
}

class Square extends Shape {
    void draw() {
        System.out.println("Drawing Square");
    }

    void erase() {
        System.out.println("Erasing square");
    }
}

public class Main {
    public static void main(String[] args) {
        Shape s;

        s = new Circle();
        s.draw();
        s.erase();

        s = new Triangle();
        s.draw();
        s.erase();

        s = new Square();
        s.draw();
        s.erase();
    }
}
```[span_5](start_span)[span_5](end_span)[span_6](start_span)[span_6](end_span)

---

### Program 5: Interface (Resizable)

**Problem Statement:**
Develop a Java program to create an interface `Resizable` with methods `resizeWidth(int width)` and `resizeHeight(int height)` that allow an object to be resized. Create a class `Rectangle` that implements the `Resizable` interface and implements the resize methods[span_7](start_span)[span_7](end_span).

```java
interface Resizable {
    void resizeWidth(int width);
    void resizeHeight(int height);
}

class Rectangle implements Resizable {
    int width, height;

    Rectangle(int w, int h) {
        width = w;
        height = h;
    }

    public void resizeWidth(int width) {
        this.width = width;
    }

    public void resizeHeight(int height) {
        this.height = height;
    }

    void display() {
        System.out.println("Width : " + width);
        System.out.println("Height : " + height);
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 20);
        System.out.println("Original Rectangle : ");
        r.display();

        r.resizeWidth(30);
        r.resizeHeight(40);
        System.out.println("Resized Rectangle : ");
        r.display();
    }
}
