/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javapractice;
import java.util.Scanner;

public class JavaPractice {
    public static double add(double firstNum , double secondNum){
        return firstNum + secondNum;
    }
    public static double add(double firstNum , double secondNum, double thirdNum){
        return firstNum + secondNum + thirdNum;
    }
    public static double subtract(double firstNum , double secondNum){
        return firstNum - secondNum;
    }
    public static double subtract(double firstNum , double secondNum, double thirdNum){
        return firstNum - secondNum - thirdNum;
    }
    public static double multiply(double firstNum , double secondNum){
        return firstNum * secondNum;
    }
    public static double multiply(double firstNum , double secondNum, double thirdNum){
        return firstNum * secondNum * thirdNum;
    }
    public static double divide(double firstNum , double secondNum){
        if (secondNum == 0){
        System.out.println("Math Error");
        return 0.0;
        }
        else{
        return firstNum / secondNum;
        }
    }
    public static double divide(double firstNum , double secondNum, double thirdNum){
        if (secondNum == 0 || thirdNum == 0){
        System.out.println("Math Error");
        return 0.0;
        }
        else{
        return firstNum / secondNum / thirdNum;
        }
    }
    public static double power(double firstNum , double secondNum){
        return Math.pow(firstNum, secondNum);
    }
    
    public static double calculator(double a, String operator, double b){ //for +,-,*,/,^
        double calculatorAnswer;       
        switch (operator){
            case "+":
                calculatorAnswer = add(a,b);
                break;
            case "-":
                calculatorAnswer = subtract(a,b);
                break;
            case "/":
                calculatorAnswer = divide(a,b);
                break;
            case "*":
                calculatorAnswer = multiply(a,b);
                break;
             case "^":
                calculatorAnswer = power(a,b);
                break;
            default:
                System.out.println("Invalid input");
                calculatorAnswer = 0.0; 
                break;
            }
        return calculatorAnswer;
    }
    
    public static String operator(Scanner input){
    System.out.print("Choose an operator (+,-,/,*,^): ");
    String userInput = input.next();
    while(!((userInput.equals("+")) ||(userInput.equals("-")) ||(userInput.equals("*")) ||(userInput.equals("/")) ||(userInput.equals("^")))){
    System.out.print("Invalid operator. Choose again (+,-,/,*,^): ");
    userInput = input.next();
    }
    return userInput;
    }
    
    public static double userNum(Scanner input){
        System.out.print("Enter a number: ");
        String numAsString = input.next();
        int i;
        for (i=0 ; i <numAsString.length(); ++i){
            if (!Character.isDigit(numAsString.charAt(i))){
            System.out.print("Invalid. Enter a number: ");
            numAsString = input.next();
            }  
        }
        double num = Double.parseDouble(numAsString);        
        return num;
    }
    
    public static int choice(Scanner input){
    System.out.print("Will you work with 2 or 3 numbers? ");
    int theirChoice = input.nextInt();
    while (theirChoice != 2 && theirChoice != 3){
        System.out.print("Invalid choice. Choose again (2 or 3): ");
        theirChoice = input.nextInt();
    }
    if (theirChoice == 2){
    return 2;
    }
    else if (theirChoice == 3){
        return 3;
    }
    return theirChoice;
    }
    
    public static void askAndPrintCalculations(Scanner input){
        int howManyNums = choice(input);
        if (howManyNums == 2){
            double num1 = userNum(input);
            String operator = operator(input);
            double num2 = userNum(input);
            double result = calculator(num1, operator, num2);
            System.out.printf("%.3f\n", result);
        }
        else {
            double num1 = userNum(input);
            String operator = operator(input);
            double num2 = userNum(input);
            String operator2 = operator(input);
            double num3 = userNum(input);
            
            if (operator2.equals("^") && (operator.equals("*") || operator.equals("/"))){
                double step1 = calculator(num2, operator2, num3);
                double result = calculator(step1, operator, num1);
                System.out.printf("%.3f\n", result);
            }
            
            else if ((operator.equals("+") || operator.equals("-")) && (operator2.equals("*") || operator2.equals("/"))){
                double step1 = calculator(num2, operator2, num3);
                double result = calculator(step1, operator, num1);
                System.out.printf("%.3f\n", result);
            }
            else {
                double step1 = calculator(num1, operator, num2);
                double result = calculator(step1, operator2, num3);
                System.out.printf("%.3f\n", result);            
            }
            
        }
    }
        
    public static void welcomeToCalc(){
    System.out.println("Calculator!");
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in); 
        String questionAns;
        boolean yesOrNo;
        do{
        welcomeToCalc();
        askAndPrintCalculations(input);
        System.out.print("Calculate again? (yes/no): ");
        questionAns = input.next();
        }while(yesOrNo = questionAns.equalsIgnoreCase("yes"));
        System.out.println("Calculator Over!");
       
    }
    
    
    
    
 
    
    
    
    
    
}
