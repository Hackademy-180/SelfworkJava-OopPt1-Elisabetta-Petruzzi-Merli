public class App {
    public static void main(String[] args){
        Person p1 = new Person("Mario", 30);
        Person p2 = new Person("Mario",30);

        if(p1.equals(p2)){
            System.out.println("Le due persone sono uguali");
        }else{
            System.out.println("Le due persone sono diverse");
        }

        Student s1 = new Student("Luca", 20,"1234" );
        Teacher t1 = new Teacher("Anna", 45, "Java");

        System.out.println("Studente:" + s1.getName() + " " + s1.getAge() + " " + s1.getMatricola());
        System.out.println("Professore:" + t1.getName() + " " + t1.getAge() + " " + t1.getMateria());
    }
}
