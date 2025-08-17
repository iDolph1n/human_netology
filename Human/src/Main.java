public class Main {
    public static void main(String[] args) {
        Person mom = new PersonBuilder()
                .setName("Анна")
                .setSurname("Петрова")
                .setGender(Person.Gender.FEMALE)
                .setAge(34)
                .setAddress("гор. Екатеринбург")
                .build();

        Person son = mom.newChildBuilder(Person.Gender.MALE)
                .setName("Антон")
                .setAge(7)
                .build();

        Person daughter = mom.newChildBuilder(Person.Gender.FEMALE)
                .setName("Мария")
                .setAge(10)
                .build();

        System.out.println("У " + mom + " есть сын, " + son + " и дочь, " + daughter);

        try {
            // Не хватает обязательных полей
            new PersonBuilder().build();
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }

        try {
            // Возраст недопустимый
            new PersonBuilder().setAge(-100).build();
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
}
