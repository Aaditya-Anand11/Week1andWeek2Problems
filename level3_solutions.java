import java.util.Scanner;

class Problem1CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double celsius = input.nextDouble();
        double fahrenheitResult = (celsius * 9 / 5) + 32;

        System.out.printf("The %.2f celsius is %.2f fahrenheit%n", celsius, fahrenheitResult);
    }
}

class Problem2FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double fahrenheit = input.nextDouble();
        double celsiusResult = (fahrenheit - 32) * 5 / 9;

        System.out.printf("The %.2f fahrenheit is %.2f celsius%n", fahrenheit, celsiusResult);
    }
}

class Problem3SalaryBonusIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double salary = input.nextDouble();
        double bonus = input.nextDouble();
        double income = salary + bonus;

        System.out.printf("The salary is INR %.2f and bonus is INR %.2f. Hence Total Income is INR %.2f%n",
                salary, bonus, income);
    }
}

class Problem4TravelComputationWithInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.next();
        String fromCity = input.next();
        String viaCity = input.next();
        String toCity = input.next();
        double fromToVia = input.nextDouble();
        double viaToFinalCity = input.nextDouble();
        int timeFromToVia = input.nextInt();
        int timeViaToFinalCity = input.nextInt();

        double totalDistance = fromToVia + viaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.printf("The Total Distance travelled by %s from %s to %s via %s is %.2f km and the Total Time taken is %d minutes%n",
                name, fromCity, toCity, viaCity, totalDistance, totalTime);
    }
}

class Problem5SwapTwoNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1 = input.nextInt();
        int number2 = input.nextInt();

        int temp = number1;
        number1 = number2;
        number2 = temp;

        System.out.println("The swapped numbers are " + number1 + " and " + number2);
    }
}

class Problem6AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double rounds = 5000 / perimeter;

        System.out.printf("The total number of rounds the athlete will run is %.2f to complete 5 km%n", rounds);
    }
}

class Problem7ChocolateDistribution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numberOfChocolates = input.nextInt();
        int numberOfChildren = input.nextInt();

        int chocolatesPerChild = numberOfChocolates / numberOfChildren;
        int remainingChocolates = numberOfChocolates % numberOfChildren;

        System.out.printf("The number of chocolates each child gets is %d and the number of remaining chocolates are %d%n",
                chocolatesPerChild, remainingChocolates);
    }
}

class Problem8SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double principal = input.nextDouble();
        double rate = input.nextDouble();
        double time = input.nextDouble();

        double simpleInterest = (principal * rate * time) / 100;

        System.out.printf("The Simple Interest is %.2f for Principal %.2f, Rate of Interest %.2f and Time %.2f%n",
                simpleInterest, principal, rate, time);
    }
}

class Problem9PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double weightPounds = input.nextDouble();
        double weightKg = weightPounds / 2.2;

        System.out.printf("The weight of the person in pounds is %.2f and in kg is %.2f%n", weightPounds, weightKg);
    }
}

class Problem10MaxHandshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numberOfStudents = input.nextInt();
        int maxHandshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        System.out.println("The maximum number of handshakes are " + maxHandshakes);
    }
}

class Problem11PoundToKilogram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double weightPound = input.nextDouble();
        double weightKg = weightPound / 2.2;

        System.out.printf("The weight of the person in pound is %.2f and in kg is %.2f%n", weightPound, weightKg);
    }
}
