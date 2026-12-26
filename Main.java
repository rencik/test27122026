import java.util.Scanner;
void main() {
    Scanner scan = new Scanner(System.in);
    int num = scan.nextInt();
    int digit;
    int sum = 0;
    int count = 0;
    int chislo = 0;
    while (num != 0){
        digit = num%10;
        if(digit%2 == 0){
            count++;
        }
        if ((digit == 7)||(digit == 1)){
            chislo = 1;
        }
        sum = sum + digit;
        num = num/10;
    }
    System.out.println(sum);
    System.out.println("Чётных чисел: " + count);
    if (chislo == 1){
        System.out.println("В числе есть цифра 1 или 7");
    }else {
        System.out.println("В числе нет цифры 7 или 1");
    }
}