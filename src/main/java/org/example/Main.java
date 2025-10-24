package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        Figure circle = new Circle(7.9);
        Figure rectangle = new Rectangle(13.0, 64.0);
        Figure triangle = new Triangle(5.3, 6.2, 4.3);

        List<Figure> figures = new ArrayList<Figure>();
        figures.add(circle);
        figures.add(rectangle);
        figures.add(triangle);

        for (Figure figure : figures) {
            System.out.printf("%.2f%n", GeometryUtils.metersToYards(figure.getPerimeter())); // Util(1.0.0) - перевод из метров в ярды
            System.out.printf("%.2f%n", GeometryUtils.toCentimeters(figure.getPerimeter())); // Util(1.1.0) - перевод из метров в санитметры
        }

        TdFigure cylinder = new Cylinder(6.4, 43.0);
        TdFigure parallelepiped = new Parallelepiped(11.0, 15.0, 7.0);
        TdFigure spere = new Sphere(12.32); // в версии 1.0.0 просит два аргумента, в место одного (ошибка)

        System.out.println();
        int com = GeometryUtils.areaComparison(cylinder.getVolumeOfFigure(), parallelepiped.getVolumeOfFigure());
        if (com == 0) {
            System.out.println("Фигуры равны по объёму");
        } else if (com > 0) {
            System.out.println("Цилиндр больше");
        } else System.out.println("Параллелепипед больше");
    }
}