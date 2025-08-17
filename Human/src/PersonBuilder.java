public class PersonBuilder {
    private String name;
    private String surname;
    private Integer age;
    private String address;
    private Person.Gender gender;

    public PersonBuilder setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        this.name = name;
        return this;
    }

    public PersonBuilder setSurname(String surname) {
        if (surname == null || surname.isBlank()) {
            throw new IllegalArgumentException("Фамилия не может быть пустой");
        }
        this.surname = surname;
        return this;
    }

    public PersonBuilder setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
        this.age = age;
        return this;
    }

    public PersonBuilder setAddress(String address) {
        this.address = address;
        return this;
    }

    public PersonBuilder setGender(Person.Gender gender) {
        if (gender == null) {
            throw new IllegalArgumentException("Пол обязателен");
        }
        this.gender = gender;
        return this;
    }

    public Person build() {
        if (name == null) throw new IllegalStateException("Не указано имя");
        if (surname == null) throw new IllegalStateException("Не указана фамилия");
        if (gender == null) throw new IllegalStateException("Не указан пол");

        Person person;
        if (age != null) {
            person = new Person(name, surname, gender, age);
        } else {
            person = new Person(name, surname, gender);
        }
        if (address != null) {
            person.setAddress(address);
        }
        return person;
    }
}