//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // задача 1
        byte smol = 1;
        short potat = 2;
        int normal = 3;
        long johnson = 4L;
        float raft = 5.0f;
        double down = 6.5;
        System.out.println("Значение переменной smol с типом byte равно " + smol);
        System.out.println("Значение переменной potat с типом short равно " + potat);
        System.out.println("Значение переменной normal с типом int равно " + normal);
        System.out.println("Значение переменной johnson с типом long равно " + johnson);
        System.out.println("Значение переменной raft с типом float равно " + raft);
        System.out.println("Значение переменной down с типом double равно " + down);

        // задача 2
        float number1 = 27.12f;
        long number2 = 987678965549L;
        float number3 = 2.786f;
        short number4 = 569;
        short number5 = -159;
        short number6 = 27897;
        byte number7 = 67;
        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);
        System.out.println(number4);
        System.out.println(number5);
        System.out.println(number6);
        System.out.println(number7);

        // задача 3
        byte lpStudents = 23;
        byte asStudents = 27;
        byte eaStudents = 30;
        short paper = 480;
        int paperPerSudent = paper / (lpStudents + asStudents + eaStudents);
        System.out.println("На каждого ученика рассчитано " + paperPerSudent + " листов бумаги");

        // задача 4
        byte bottlesIn2Minutes = 16;
        byte minutes = 2;
        int bottlesPerMinute = bottlesIn2Minutes / minutes;
        int bottlesIn20 = bottlesPerMinute * 20;
        int bottlesPerDay = bottlesPerMinute * 60 * 24;
        int bottlesIn3Days = bottlesPerDay * 3;
        int bottlesPerMonth = bottlesPerDay * 30;
        System.out.println("За 20 минут машина произвела " + bottlesIn20 + " штук бутылок");
        System.out.println("За сутки машина произвела " + bottlesPerDay + " штук бутылок");
        System.out.println("За 3 дня машина произвела " + bottlesIn3Days + " штук бутылок");
        System.out.println("За месяц машина произвела " + bottlesPerMonth + " штук бутылок");

        // задача 5
        byte buckets = 120;
        byte whiteBucketsPerClassroom = 2;
        byte brownBucketsPerClassroom = 4;
        int classrooms = buckets / (whiteBucketsPerClassroom + brownBucketsPerClassroom);
        int whitePaint = classrooms * whiteBucketsPerClassroom;
        int brownPaint = classrooms * brownBucketsPerClassroom;
        System.out.println("В школе, где " + classrooms + " классов, нужно " + whitePaint + " банок белой краски и " + brownPaint + " банок коричневой краски");

        // задача 6
        short bananas = 5 * 80;
        short milk = 105 * 2;
        short iceCream = 100 * 2;
        short eggs = 4 * 70;
        float nutritionWeight = (bananas + milk + iceCream + eggs) / 1000f;
        System.out.println("Вес спортзавтрака равен " + nutritionWeight + "кг");

        // задача 7
        short totalWeightLoss = 7 * 1000;
        short minimumWeightLoss = 250;
        short maximumWeightLoss = 500;
        int minimumWeightLossDays = totalWeightLoss / minimumWeightLoss;
        int maximumWeightLossDays = totalWeightLoss / maximumWeightLoss;
        System.out.println("Спортсмену понадобится " + minimumWeightLossDays + " дней, чтобы потерять 7кг по 250 грамм в день или " + maximumWeightLossDays + " дней по 500 грамм в день");

        // задача 8
        int mashaSalary = 67760;
        int denisSalary = 83690;
        int krisSalary = 76230;
        // зп после повышения
        int mashaRaise = (mashaSalary * 10 / 100) + mashaSalary;
        int denisRaise = (denisSalary * 10 / 100) + denisSalary;
        int krisRaise = (krisSalary * 10 / 100) + krisSalary;
        // годовой доход после повышения
        int mashaRaisedIncome = mashaRaise * 12;
        int denisRaisedIncome = denisRaise * 12;
        int krisRaisedIncome = krisRaise * 12;
        // годовой доход до повышения
        int mashaPreviousIncome = mashaSalary * 12;
        int denisPreviousIncome = denisSalary * 12;
        int krisPreviousIncome = krisSalary * 12;
        // разница в годовом доходе до и после повышения
        int mashaDifference = mashaRaisedIncome - mashaPreviousIncome;
        int denisDifference = denisRaisedIncome - denisPreviousIncome;
        int krisDifference = krisRaisedIncome - krisPreviousIncome;

        System.out.println("Маша теперь получает " + mashaRaise + " рублей. Годовой доход вырос на " + mashaDifference + " рублей.");
        System.out.println("Денис теперь получает " + denisRaise + " рублей. Годовой доход вырос на " + denisDifference + " рублей.");
        System.out.println("Кристина теперь получает " + krisRaise + " рублей. годовой доход вырос на " + krisDifference + " рублей.");
        }
    }
