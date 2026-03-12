public class Student extends Person {
    
    private String matricola;

    public Student(String name, int age, String matricola) {
        super(name, age);
        this.matricola = matricola;
        
    }

    public String getMatricola(){
        return matricola;
    }

    public void setMatricola(String matricola){
        this.matricola = matricola;
    }

    

    
}
