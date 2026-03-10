import java.util.Scanner;

class Problem1HarryAge {
    public static void main(String[] args) {
        String name = "Harry";
        int birthYear = 2000;
        int currentYear = 2024;
        int age = currentYear - birthYear;

        System.out.println(name + "'s age in " + currentYear + " is " + age);
    }
}

class Problem2SamAveragePCM {
    public static void main(String[] args) {
        String name = "Sam";
        int maths = 94;
        int physics = 95;
        int chemistry = 96;
        double average = (maths + physics + chemistry) / 3.0;

        System.out.printf("%s's average mark in PCM is %.2f%n", name, average);
    }
}

class Problem3KmToMilesFixed {
    public static void main(String[] args) {
        double distanceKm = 10.8;
        double miles = distanceKm / 1.6;

        System.out.printf("The distance %.2f km in miles is %.2f%n", distanceKm, miles);
    }
}

class Problem4ProfitLoss {
    public static void main(String[] args) {
        double costPrice = 129;
        double sellingPrice = 191;
        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100;

        System.out.printf("The Cost Price is INR %.2f and Selling Price is INR %.2f%n" +
                "The Profit is INR %.2f and the Profit Percentage is %.2f%%%n",
                costPrice, sellingPrice, profit, profitPercentage);
    }
}

class Problem5PensDistribution {
    public static void main(String[] args) {
        int totalPens = 14;
        int students = 3;
        int pensPerStudent = totalPens / students;
        int remainingPens = totalPens % students;

        System.out.println("The Pen Per Student is " + pensPerStudent +
                " and the remaining pen not distributed is " + remainingPens);
    }
}

class Problem6DiscountedFeeFixed {
    public static void main(String[] args) {
        double fee = 125000;
        double discountPercent = 10;
        double discountAmount = fee * discountPercent / 100;
        double finalFee = fee - discountAmount;

        System.out.printf("The discount amount is INR %.2f and final discounted fee is INR %.2f%n",
                discountAmount, finalFee);
    }
}

class Problem7EarthVolume {
    public static void main(String[] args) {
        double radiusKm = 6378;
        double pi = Math.PI;
        double volumeKm3 = (4.0 / 3.0) * pi * Math.pow(radiusKm, 3);
        double kmToMiles = 0.621371;
        double volumeMiles3 = volumeKm3 * Math.pow(kmToMiles, 3);

        System.out.printf("The volume of earth in cubic kilometers is %.2f and cubic miles is %.2f%n",
                volumeKm3, volumeMiles3);
    }
}

class Problem8KmToMilesInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double km = input.nextDouble();
        double miles = km / 1.6;

        System.out.printf("The total miles is %.2f mile for the given %.2f km%n", miles, km);
    }
}

class Problem9DiscountedFeeInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double fee = input.nextDouble();
        double discountPercent = input.nextDouble();
        double discountAmount = fee * discountPercent / 100;
        double finalFee = fee - discountAmount;

        System.out.printf("The discount amount is INR %.2f and final discounted fee is INR %.2f%n",
                discountAmount, finalFee);
    }
}

class Problem10HeightConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double heightCm = input.nextDouble();
        double totalInches = heightCm / 2.54;
        int feet = (int) (totalInches / 12);
        double inches = totalInches - (feet * 12);

        System.out.printf("Your Height in cm is %.2f while in feet is %d and inches is %.2f%n",
                heightCm, feet, inches);
    }
}
