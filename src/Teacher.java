public class Teacher extends Person{

    private String materia;

    public Teacher(String name, int age, String materia) {
        super(name, age);
        this.materia = materia;
        
    }

    public String getMateria(){
        return materia;
    }
    public void setMateria(String materia){
        this.materia = materia;
    }

}
