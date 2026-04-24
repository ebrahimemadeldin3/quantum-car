interface Engine {
    void increaseSpeed();
    void decreaseSpeed();
    void updateSpeed(int carSpeed);
}

class GasolineEngine implements Engine {
    private int speed = 0;

    public void increaseSpeed() {
        speed++;
    }

    public void decreaseSpeed() {
        if (speed > 0) speed--;
        else speed = 0;
    }

    public void updateSpeed(int carSpeed) {
        System.out.println("Gasoline Engine Current Speed is: " + carSpeed);
    }
}

class ElectricEngine implements Engine {
    private int speed = 0;

    public void increaseSpeed() {
        speed++;
    }

    public void decreaseSpeed() {
        if (speed > 0) speed--;
        else speed = 0;
    }

    public void updateSpeed(int carSpeed) {
        System.out.println("Electric Engine Current Speed is: " + carSpeed);
    }
}

class HybridEngine implements Engine {
    private GasolineEngine gasEngine = new GasolineEngine();
    private ElectricEngine elecEngine = new ElectricEngine();
    private int currentSpeed = 0;

    public void increaseSpeed() {
        if (currentSpeed < 50) {
            elecEngine.increaseSpeed();
        } else {
            gasEngine.increaseSpeed();
        }
    }

    public void decreaseSpeed() {
        if (currentSpeed < 50) {
            elecEngine.decreaseSpeed();
        } else {
            gasEngine.decreaseSpeed();
        }
    }

    public void updateSpeed(int carSpeed) {
        currentSpeed = carSpeed;

        if (carSpeed < 50) {
            System.out.println("Using Electric Engine at speed: " + carSpeed);
            elecEngine.updateSpeed(carSpeed);
        } else {
            System.out.println("The Car is using Gasoline Engine With Speed: " + carSpeed);
            gasEngine.updateSpeed(carSpeed);
        }
    }
}

class Car {
    Engine engine;
    int speed = 0;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Engine is Replaced Successfully");
    }

    public void start() {
        speed = 0;
        System.out.println("Car is Starting to Move");
        engine.updateSpeed(speed);
    }

    public void stop() {
        if (speed != 0) {
            System.out.println("Car must stop after braking first. Current speed: " + speed);
            return;
        }

        System.out.println("Car is Stopped");
        engine.updateSpeed(speed);
    }

    public void accelerate() {
        if (speed < 200) {
            speed += 20;
            engine.updateSpeed(speed);
            System.out.println("Car is moving at speed: " + speed);
        }
    }

    public void brake() {
        if (speed > 0) {
            speed -= 20;
        }

        if (speed < 0) speed = 0;

        engine.updateSpeed(speed);
        System.out.println("Car is moving at speed: " + speed);
    }
} 

class CarFactory {

    public static Car createCar(String type) {
        Engine engine;

        switch (type.toLowerCase()) {
            case "gas":
                engine = new GasolineEngine();
                break;

            case "electric":
                engine = new ElectricEngine();
                break;

            case "hybrid":
                engine = new HybridEngine();
                break;

            default:
                throw new IllegalArgumentException("Invalid car type");
        }
        return new Car(engine);
    }

    public static void replaceEngine(Car car, String type) {
        Engine newEngine;

        switch (type.toLowerCase()) {
            case "gas":
                newEngine = new GasolineEngine();
                break;

            case "electric":
                newEngine = new ElectricEngine();
                break;

            case "hybrid":
                newEngine = new HybridEngine();
                break;

            default:
                throw new IllegalArgumentException("Invalid car type");
        }
        car.setEngine(newEngine);
    }
}

public class Main {
    public static void main(String[] args) {
        Car myCar = CarFactory.createCar("gas");

        myCar.start();
        myCar.accelerate();
        myCar.accelerate();
        myCar.brake();
        myCar.stop();

        CarFactory.replaceEngine(myCar, "electric");

        myCar.start();
        myCar.accelerate();
        myCar.brake();
        myCar.stop();
    }
}