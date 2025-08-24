package Homework_1;

import java.util.StringTokenizer;

public class CheckGreeting {
    /**
     * Убедитесь, что приветствие greeting имеет вид
     * Привет, Иван Иванов!
     * или
     * Привет,Петр Первый!
     * т.е. начинается на Привет, заканчивается на !
     * и содержит 2 слова для имени и фамилии
     * причем имя и фамилия не короче 3 букв
     * и начинаются с большой буквы
     */
    public static boolean checkGreeting(String name) {
        boolean flagFirstNameGood = false;
        boolean flagSecondNameGood = false;
        String newName = name.trim();

        if (newName.startsWith("Привет,") && newName.endsWith("!")) {                                //Проверяю самое простое условие, чтобы не делать лишние операции над теми строками, которые не проходят по нему
            StringTokenizer st = new StringTokenizer(newName, " !");                           //Указал два разделителя " " и "!"
            for (int i = 0; st.hasMoreTokens(); i++) {                                               //С помощью индекса скипаю лишние слова из Токенайзера, мне нужны только 2 и 3 слова: Имя и Фамилия
                String buff = st.nextToken();
                if (i == 1 && (Character.isUpperCase(buff.charAt(0))) && buff.length() >= 3) {       //Проверка на первую заглавную букву и количество символов в имени не менее трёх
                    flagFirstNameGood = true;
                }
                if (i == 2 && Character.isUpperCase(buff.charAt(0)) && buff.length() >= 3) {
                    flagSecondNameGood = true;
                }
                if (flagFirstNameGood && flagSecondNameGood) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(checkGreeting(" Привет,  Петя иваныч  ! "));
        System.out.println(checkGreeting("Привет, Петр Иваныч!"));
        System.out.println(checkGreeting("Привет, Сунь Ху!"));

    }
}
