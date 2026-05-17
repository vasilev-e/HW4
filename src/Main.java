import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
//Задача 1
        int age = 25;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }
//Задача 2
        int temperature = 10;
        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки");
        }
//Задача 3
        int speed = 50;
        if (speed <= 60) {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        } else {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
        }
// Задача 4
        age = 24;
        if (age >= 2 && age < 7) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в детский сад");
        } else {
            if (age >= 7 && age < 18) {
                System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в школу");
            } else {
                if (age >= 18 && age < 24) {
                    System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в университет");
                } else {
                    if (age >= 24) {
                        System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить на работу");
                    }
                }
            }
//Задача 5
            age = 17;
            if (age < 5) {
                System.out.println("Если возраст ребенка равен " + age + ", то ему нельзя кататься на аттракционе");
            } else {
                if (age >= 5 && age <= 14) {
                    System.out.println("Если возраст ребенка равен " + age + ", то ему можно кататься на аттракционе в сопровождении");
                } else {
                    if (age > 14) {
                        System.out.println("Если возраст ребенка равен " + age + ", то ему можно кататься без сопровождения взрослого");
                    }
                }
            }

//Задача 6
            int passengers = 102;
            int carCapacity = 102;
            int seatsTotal = 60;
            if (passengers < seatsTotal) {
                System.out.println("В вагоне свободно " + (seatsTotal - passengers) + " сидячих мест)");
            } else if (passengers >= seatsTotal && passengers < carCapacity) {
                System.out.println("В вагоне свободно " + (carCapacity - passengers) + " стоячих мест");
            } else {
                System.out.println("В вагоне мест нет");

            }

//Задача 7
            int one = 5;
            int two = 2;
            int three = 3;
            if (one > two && one > three) {
                System.out.println("one самое большое число");
            } else if (two > one && two > three) {
                System.out.println("two самое большое число");
            } else if (three > one && three > two) {
                System.out.println("three самое большое число");
            } else {
                System.out.println("Нельзя обозначить одно самое большое число");
            }
        }
    }
}
