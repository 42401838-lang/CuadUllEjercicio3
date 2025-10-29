/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuaduiiejercicio3;

/**
 *
 * @author HP
 */
public class Ecuaciones {
    private double a = 1.0;
    private double b = 5.0;
    private double c = 2.0;
    private double res;

    public double valorParaX(double x){
        res = ((a*(x*x*x)) + (b*(x*x)) - (c*x)+ 3);
        return res;
    }
}


