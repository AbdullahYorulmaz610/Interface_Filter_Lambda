import java.util.ArrayList;
import java.util.List;

public class PersonFilterTest {
    public static void main(String[] args) {
        // Test üçün Person siyahısı yaradırıq
        List<Person> people = new ArrayList<>();
        people.add(new Person("Ali", 25));
        people.add(new Person("Nigar", 17));
        people.add(new Person("Veli", 32));
        people.add(new Person("Ayan", 19));

        // --- LAMBDA IMPLEMENTASIYALARI ---

        // 1. Yetkinlik yaşına çatmış şəxsləri filtrləyən (yaşı 18-dən böyük və ya bərabər)
        PersonFilter adultFilter = (person) -> person.getAge() >= 18;

        // 2. Adı 'A' hərfi ilə başlayanları filtrləyən
        PersonFilter nameStartsWithAFilter = (person) -> person.getName().startsWith("A");


        // --- FİLTRLƏMƏ ƏMƏLİYYATLARI ---

        System.out.println("\n--- PersonFilter Yoxlamaları ---");

        System.out.println("Bütün insanlar:");
        printFilteredPeople(people, (person) -> true); // Bütün insanları çap etmək üçün həmişə true qaytaran filtr

        System.out.println("\nYetkinlik yaşına çatanlar (yaş >= 18):");
        printFilteredPeople(people, adultFilter);

        System.out.println("\nAdı 'A' ilə başlayanlar:");
        printFilteredPeople(people, nameStartsWithAFilter);

    }

    /**
     * Verilmiş siyahını verilmiş filtrə görə yoxlayıb nəticələri çap edən köməkçi metod.
     * @param people İnsanların siyahısı
     * @param filter Tətbiq ediləcək filtr (lambda ifadəsi)
     */
    public static void printFilteredPeople(List<Person> people, PersonFilter filter) {
        for (Person person : people) {
            // Əgər person obyekti filtrin şərtini ödəyirsə...
            if (filter.filter(person)) {
                // ...onu çap et.
                System.out.println(person);
            }
        }
    }
}