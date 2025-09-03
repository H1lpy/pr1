import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1
        double rubles = 30002.7;
        double rateUSD = 78.5;
        double dollars = rubles / rateUSD;
        System.out.println(String.format("У вас на счету %s рублей. В долларах это %s долларов. Так держать!", rubles, dollars));

        //2
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Введите погоду: ");
        String weather = scanner.next();
        if (weather.equals("Дождь")){
            System.out.println("Беру с собой зонт");
        }
        else {
            System.out.println("Иду налегке");
        }
        System.out.println("Люблю гулять!");

        //3
        System.out.printf("Введите кол-во яйц: ");
        int eggs = scanner.nextInt();
        if (eggs >= 3){
            System.out.println("Рекомендую приготовить омлет.");
        }
        else {
            System.out.println("Рекомендую позавтракать бутербродами.");
        }
        System.out.println("Приятного аппетита!");
    }
}