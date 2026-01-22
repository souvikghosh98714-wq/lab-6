class B1 {
    double rate = 5.0; // non-static

    static class InterestCalculator {
        static double calculateSI(double p, double r, double t) {
            // Cannot access non-static member 'rate' here
            return (p * r * t) / 100;
        }
    }

    public static void main(String[] args) {
        double si = InterestCalculator.calculateSI(1000, 5, 2);
        System.out.println("Simple Interest: " + si);
    }
}
