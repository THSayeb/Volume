class Volume {

    private double side;
    private double radius;
    private double height;

    public void setCube(double side) {
        this.side = side;
    }

    public void setCylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public void setSphere(double radius) {
        this.radius = radius;
    }

    public double cubeVolume() {
        return side * side * side;
    }

    public double cylinderVolume() {
        return Math.PI * radius * radius * height;
    }

    public double sphereVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }
}

class Main {
    public static void main(String[] args) {

        Volume v = new Volume();

        v.setCube(4);
        System.out.println("Volume of Cube: " + v.cubeVolume());

        v.setCylinder(3, 5);
        System.out.println("Volume of Cylinder: " + v.cylinderVolume());

        v.setSphere(3);
        System.out.println("Volume of Sphere: " + v.sphereVolume());
    }
}
