package entities;

public class cont {

    private int number;
    private String name;
    private float deposit;
    private float money;


    public cont(int number, String name, float deposit, float money) {
        this.number = number;
        this.name = name;
        this.deposit = deposit;
        this.money = money;
    }

    public cont(int number, String name, float money) {
        this.number = number;
        this.name = name;
        this.money = money;
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public float getDeposit() {
        return deposit;
    }

    public float getMoney() {
        return money;
    }

    public void setName() {
        this.name = name;
    }

    public void depositMoney(float money, float deposit) {
        this.money = getMoney() + deposit;
    }

    public void withdrawallMoney(float money, float deposit) {
        this.money = getMoney() - deposit;
    }





}
