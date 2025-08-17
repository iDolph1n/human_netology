import java.util.OptionalInt;
import java.util.Objects;

public class Person {
    public enum Gender { MALE, FEMALE }

    protected final String name;
    protected final String surname;
    protected final Gender gender;
    protected OptionalInt age = OptionalInt.empty();
    protected String address;

    public Person(String name, String surname, Gender gender) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (surname == null || surname.isBlank()) {
            throw new IllegalArgumentException("Фамилия не может быть пустой");
        }
        if (gender == null) {
            throw new IllegalArgumentException("Пол обязателен");
        }
        this.name = name;
        this.surname = surname;
        this.gender = gender;
    }

    public Person(String name, String surname, Gender gender, int age) {
        this(name, surname, gender);
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
        this.age = OptionalInt.of(age);
    }

    public boolean hasAge() {
        return age.isPresent();
    }

    public boolean hasAddress() {
        return address != null;
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public Gender getGender() { return gender; }
    public OptionalInt getAge() { return age; }
    public String getAddress() { return address; }

    public void setAddress(String address) {
        this.address = address;
    }

    public void happyBirthday() {
        if (hasAge()) {
            age = OptionalInt.of(age.getAsInt() + 1);
        } else {
            throw new IllegalStateException("Возраст неизвестен, невозможно увеличить");
        }
    }

    @Override
    public String toString() {
        return name + " " + surname +
                (hasAge() ? ", " + age.getAsInt() + " лет" : "") +
                (hasAddress() ? ", живёт в " + address : "");
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, gender, age, address);
    }

    // метод для получения фамилии ребёнка в зависимости от пола
    private String childSurname(Gender childGender) {
        if (childGender == Gender.MALE) {
            // мужская форма
            if (surname.endsWith("а")) {
                return surname.substring(0, surname.length() - 1);
            }
            return surname;
        } else {
            // женская форма
            if (surname.endsWith("а")) {
                return surname;
            }
            return surname + "а";
        }
    }

    public PersonBuilder newChildBuilder(Gender childGender) {
        PersonBuilder builder = new PersonBuilder()
                .setSurname(childSurname(childGender))
                .setAge(0)
                .setGender(childGender);
        if (this.hasAddress()) {
            builder.setAddress(this.address);
        }
        return builder;
    }
}