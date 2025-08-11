public class Main {
    public static void main(String[] args) {
        int age = 18;
        if (age >= 18) {
            System.out.println("Он совершеннолетний");
        } else {
            System.out.println("Он не достиг совершеннолетия, нужно немного подождать.");
        }
        int temperature = 5;
        if (temperature < 5) {
            System.out.println("На улице холодно, нужно идти в шапке");
        } else {
            System.out.println("Сегодня тепло, можно идти без шапки");
        }
        int speed = 70;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + ", то придется платить штраф");
        } else {
            System.out.println("Если скорость " + speed + ", то можно ехать спокойно");
        }
        int year = 9;
        if (year >= 2 && year <= 6) {
            System.out.println("Если возраст человека равен " + year + ", то ему нужно ходить в детский сад");
        } else if (year >= 7 && year <= 17) {
            System.out.println("Если возраст человека равен " + year + ", то ему нужно ходить в школу");
        } else if (year >= 18 && year <= 24) {
            System.out.println("Если возраст человека равен " + year + ", то ему нужно ходить в университет");
        } else if (year > 24) {
            System.out.println("Если возраст человека равен " + year + ", то ему нужно ходить на работу");
        }
        int childrenAge = 9;
        if (childrenAge < 5) {
            System.out.println("Нельзя кататься на аттракционе");
        } else if (childrenAge >= 5 && childrenAge < 14) {
            System.out.println("Можно кататься на аттракционе, в сопровождении");
        } else if (childrenAge >= 14) {
            System.out.println("Можно кататься на аттракционе, без сопровождения");
        }

        int people = 105;
        if (people >= 60 && people<=102) {
            System.out.println("Если в вагоне " + people + " человек, то остались только стоячие места");
        } else if (people > 102) {
            System.out.println("Если в вагоне " + people + " человек, то мест не осталось");
        } else if (people < 60) {
            System.out.println("Если в вагоне " + people + " человек, то остались и сидячие и стоячие места");
        }

        int one = 5;
        int two = 6;
        int three = 3;
        if (one > two && one > three){
            System.out.println("Переменная " + one + " большее");
        } else if (two>one && two>three) {
            System.out.println("Переменная " + two + " большее");
        } else if (three>one && three>two){
            System.out.println("Переменная " + three + " большее");
        }
    }
}
