// ===============================
// FIGURE 1 – Interface Segregation Principle
// ===============================

interface CloudStorageProvider {
    void uploadFile(String fileName);
    void downloadFile(String fileName);
}

interface CloudMediaProvider {
    void playMedia(String fileName);
}

class Amazon implements CloudStorageProvider, CloudMediaProvider {
    public void uploadFile(String fileName) {
        System.out.println("Amazon uploading: " + fileName);
    }

    public void downloadFile(String fileName) {
        System.out.println("Amazon downloading: " + fileName);
    }

    public void playMedia(String fileName) {
        System.out.println("Amazon playing media: " + fileName);
    }
}

class Dropbox implements CloudStorageProvider {
    public void uploadFile(String fileName) {
        System.out.println("Dropbox uploading: " + fileName);
    }

    public void downloadFile(String fileName) {
        System.out.println("Dropbox downloading: " + fileName);
    }
}

// ===============================
// FIGURE 2 – Composition over Inheritance
// ===============================

interface Engine {
    void move();
}

class CombustionEngine implements Engine {
    public void move() {
        System.out.println("Combustion engine running");
    }
}

class ElectricEngine implements Engine {
    public void move() {
        System.out.println("Electric engine running");
    }
}

interface Driver {
    void navigate();
}

class RobotDriver implements Driver {
    public void navigate() {
        System.out.println("Robot driving autonomously");
    }
}

class HumanDriver implements Driver {
    public void navigate() {
        System.out.println("Human driving the vehicle");
    }
}

class Transport {
    private Engine engine;
    private Driver driver;

    public Transport(Engine engine, Driver driver) {
        this.engine = engine;
        this.driver = driver;
    }

    public void deliver() {
        engine.move();
        driver.navigate();
        System.out.println("Delivery completed\n");
    }
}

// ===============================
// FIGURE 3 – Dependency Inversion Principle
// ===============================

interface Company {
    void getEmployees();
}

class GameDevCompany implements Company {
    public void getEmployees() {
        System.out.println("Game Developers working");
    }
}

class OutsourcingCompany implements Company {
    public void getEmployees() {
        System.out.println("Outsourced developers working");
    }
}

class Designer {
    private Company company;

    public Designer(Company company) {
        this.company = company;
    }

    public void design() {
        company.getEmployees();
        System.out.println("Designer creating designs");
    }
}

// ===============================
// FIGURE 4 – Open/Closed Principle
// ===============================

interface Shipping {
    double getCost();
}

class GroundShipping implements Shipping {
    public double getCost() {
        return 500;
    }
}

class AirShipping implements Shipping {
    public double getCost() {
        return 1500;
    }
}

class Order {
    private Shipping shipping;

    public Order(Shipping shipping) {
        this.shipping = shipping;
    }

    public void processOrder() {
        System.out.println("Shipping cost: " + shipping.getCost());
    }
}

// ===============================
// MAIN CLASS (FOR SCREENSHOTS)
// ===============================

public class Main {
    public static void main(String[] args) {
        // Figure 1
        Amazon amazon = new Amazon();
        amazon.uploadFile("video.mp4");
        amazon.playMedia("video.mp4");

        Dropbox dropbox = new Dropbox();
        dropbox.uploadFile("document.pdf");

        // Figure 2
        Transport t1 = new Transport(new CombustionEngine(), new HumanDriver());
        t1.deliver();

        Transport t2 = new Transport(new ElectricEngine(), new RobotDriver());
        t2.deliver();

        // Figure 3
        Designer designer = new Designer(new GameDevCompany());
        designer.design();

        // Figure 4
        Order order = new Order(new AirShipping());
        order.processOrder();
    }
}
