public class Person {
    private String name;
    private int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    // Getter
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }

    // Setter
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    // metodo equals

    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        
        Person p = (Person)obj;

        return this.name.equals(p.name) && this.age == p.age;
    }
}
