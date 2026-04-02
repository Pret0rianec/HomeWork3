//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Task1
    System.out.println("    Task_1:");
    int first = 2000;
    System.out.println("Значение переменной first с типом int равно " + first);
    byte second = 1;
    System.out.println("Значение переменной second с типом byte равно " + second);
    short third = 150;
    System.out.println("Значение переменной third с типом short равно " + third);
    long fourth = 1234567L;
    System.out.println("Значение переменной fourth с типом long равно " + fourth);
    float fifth = 3.14f;
    System.out.println("Значение переменной fifth с типом float равно " + fifth);

    // Task2
    System.out.println("    Task_2:");
    double temp = 27.12;
    long payment = 987678965549L;
    float length = 2.786f;
    int brick = 569;
    short temperature = -159;
    int steps = 27897;
    byte cat = 67;

    // Task3
    System.out.println("    Task_3:");
    byte lyudPavl = 23;
    byte annSerg = 27;
    byte ekatAndr = 30;
    int paper = 480;
    int student = lyudPavl + annSerg + ekatAndr;
    int listStud = paper / student;
    System.out.println("На каждого ученика рассчитано " + listStud +" листов бумаги");

    // Task4
    System.out.println("    Task_4:");
    byte performance = 8;
    //16 бут за 2 мин это 8 бут в 1 мин
    int min20 = performance * 20;
    System.out.println("За 20 минут машина произвела " + min20 + " штук бутылок");
    int day = performance * 1440;
    System.out.println("За сутки машина произвела " + day + " штук бутылок");
    int day3 = performance * 4320;
    System.out.println("За 3 дня машина произвела " + day3 + " штук бутылок");
    int month = performance * 43800;
    System.out.println("За 1 месяц машина произвела " + month + " штук бутылок");

    // Task5
    System.out.println("    Task_5:");
    byte totalCans = 120;
    byte totalClasses = 120 / 6;
    int whitePaint = totalClasses * 2;
    int brownPaint = totalClasses * 4;
    System.out.println("В школе, где " + totalClasses + " классов, нужно " + whitePaint + " банок белой краски и " + brownPaint + " банок коричневой краски");

    // Task6
    System.out.println("    Task_6:");

}