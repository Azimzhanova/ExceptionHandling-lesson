package lesson.LMS;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //todo Homework LMS
        ///  Параллелепипедтин жана цилиндрдин площадь жана объёмун эсептеген бир программа жазабыз.
        ///  Фигуралардын параметрлерин(длина, ширина, высота,радиус) берип жатканда туура эмес маалымат
        ///  берилсе Exception ыргытып, аны оброботка кылып кандай ошибка чыкканын корсотуп берсин.

        ///         Мумкун болгон каталар:
        ///        1) берилген маалымат терс сан болсо
        ///        2) берилген маалымат сан эмес тамга болсо
        ///        3) жана озунуздор берген кошумча каталар болсо да болот

        ///   Параллелепипед:
        /// - Фигуранын аянтын эсептеген формула: 2*((height * length) + (length * width) + (height * width));
        /// - Фигуранын коломун эсептеген формула: (length*width*height);
        /// - Формулалар Parallelepiped классында жазылуусу керек

        ///   Цилиндр:
        /// - Фигуранын аянтын эсептеген формула: 2*PI * radius*( height + radius);
        /// - Фигуранын коломун эсептеген формула: (PI*radius*radius*height);
        /// - Формулалар Cylinder классында жазылуусу керек

        /// Бардык Exception дор логикасы main класста жазылcын
        /// Бардык маалмыттар консоль аркылуу берилсин
        /// Программа кайсыл фигуранын аянтын жана коломун эсептегибиз келгенин сурап, тандаган фигураны эсептеп бериши керек.

        Scanner sc = new Scanner(System.in);
        boolean continueProgram = true;

        while (continueProgram) {
            System.out.println("\nФигураны тандаңыз: 1 - Параллелепипед, 2 - Цилиндр");
            System.out.println("Мумкун болгон каталар:");
            System.out.println("1) Берилген маалымат терс сан болсо");
            System.out.println("2) Берилген маалымат сан эмес тамга болсо");
            System.out.println("3) Башка күтүлбөгөн каталар болушу мүмкүн");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1) {
                    System.out.print("Узундугун киргизиниз: ");
                    double length = Double.parseDouble(sc.nextLine());

                    System.out.print("Кеңдигин киргизиңиз: ");
                    double width = Double.parseDouble(sc.nextLine());

                    System.out.print("Бийиктигин киригзинз: ");
                    double height = Double.parseDouble(sc.nextLine());

                    Parallelepiped p = new Parallelepiped(length, width, height);

                    System.out.println("Параллелепипедтин аянты = " + p.getArea());
                    System.out.println("Параллелепипедтин колому = " + p.getVolume());

                } else if (choice == 2) {
                    System.out.print("Радиусун киргизиниз: ");
                    double radius = Double.parseDouble(sc.nextLine());

                    System.out.print("Бийиктигин киргизиниз: ");
                    double cylinderHeight = Double.parseDouble(sc.nextLine());

                    Cylinder c = new Cylinder(radius, cylinderHeight);

                    System.out.println("Цилиндрдин аянты = " + c.getArea());
                    System.out.println("Цилиндрдин колому = " + c.getVolume());

                } else {
                    System.out.println("Туура эмес тандоо! 1 же 2 танданыз");
                }

                continueProgram = false;

            } catch (NumberFormatException у) {
                System.out.println("Ката: Сиз сан киргизишиниз керек!");
            } catch (IllegalArgumentException e) {
                System.out.println("Ката: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("КАТА! " + e.getMessage());
            }
        }
        System.out.println("ПРОГРАММА АЯКТАДЫ!");










    }
}