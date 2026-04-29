package N2;

public class GrapeTree {
    private String sort;
    private int age;
    public GrapeTree(String sort, int age) {
        if (sort == null || sort.trim().isEmpty()) {
            throw new IllegalArgumentException ("Grape sort must be specified");
        }
        this.sort = sort;
        if(age < 0) {
            throw new IllegalArgumentException ("Age cannot be negative");
        }
        this.age = age;
    }
    private int getProductivity() {
        if(age < 2) {
            return 0;
        }
        else if(age <= 35) {
            return 40;
        }
        else return 30;
    }
    public void addOneYear() {}
    public String getInfo() {
        return String.format("%s gives %skg of Grapes per year", sort, getProductivity());
    }
}