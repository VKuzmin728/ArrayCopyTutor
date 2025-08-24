package Homework_1;

public class ArrayCopyTutor {
    int animals_capacity = 5;
    int animals_by = 5;
    int animals_size = 0;
    String[] animals = new String[animals_capacity];

    public void addAnimal(String animal) {
        if (animals_size < animals_capacity) {
            animals[animals_size] = animal;
            animals_size++;
        } else {
            expandAnimalsArray();
            animals[animals_size] = animal;
            animals_size++;
        }
    }

    public void expandAnimalsArray() {
        String[] newAnimals = new String[animals_capacity + animals_by];
        System.arraycopy(animals, 0, newAnimals, 0, animals_capacity);
        animals_capacity+=animals_by;
        animals = newAnimals;
    }


    public void deleteAnimals(int position) {
    String[] newAnimals = new String[animals_capacity];
    if (position>animals_capacity||position<0) {
        System.out.println("Ахуел?Такой позиции в массиве нет");
    }
    else {
        System.arraycopy(animals,0,newAnimals,0,position);
        System.arraycopy(animals,position+1,newAnimals,position,animals_capacity-position-1);
        animals=newAnimals;
    }
    }
    public void printAnimals(){
        for (String animal : animals){
            System.out.println(animal);
        }
    }

    public static void main(String[] args) {
        ArrayCopyTutor ass = new ArrayCopyTutor();
        ass.addAnimal("0");
        ass.addAnimal("1");
        ass.addAnimal("2");
        ass.addAnimal("3");
        ass.addAnimal("4");
        ass.addAnimal("5");
        ass.addAnimal("6");
        ass.addAnimal("7");
        ass.addAnimal("8");
        ass.addAnimal("9");
        ass.deleteAnimals(0);
        ass.printAnimals();

    }
}