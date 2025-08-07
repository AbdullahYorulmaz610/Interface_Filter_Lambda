public class ValidatorTest {
    public static void main(String[] args) {

        StringValidator nonEmptyValidator = (str) -> str != null && !str.isEmpty();

        // 2. String-in minimum uzunluğa malik olub-olmadığını yoxlayan validator
        // Əgər string-in uzunluğu 8-dən böyük və ya bərabərdirsə, true qaytarır.
        StringValidator minLengthValidator = (str) -> str != null && str.length() >= 8;

        // 3. String-in yalnız rəqəmlərdən ibarət olub-olmadığını yoxlayan validator
        // str.matches("\\d+") ifadəsi string-in yalnız rəqəmlərdən ibarət olduğunu yoxlayır.
        StringValidator isNumericValidator = (str) -> str != null && str.matches("\\d+");

        // 4. Email formatını sadə şəkildə yoxlayan validator
        // Email-də '@' və '.' simvollarının olmasını yoxlayır.
        StringValidator emailValidator = (str) -> str != null && str.contains("@") && str.contains(".");


        // --- YOXLAMALAR ---

        System.out.println("--- StringValidator Yoxlamaları ---");

        // Boş olmama yoxlaması
        System.out.println("Boş deyil ('hello'): " + nonEmptyValidator.validate("hello")); // true
        System.out.println("Boş deyil (' '): " + nonEmptyValidator.validate(""));      // false

        // Minimum uzunluq yoxlaması
        System.out.println("Minimum 8 simvol ('password123'): " + minLengthValidator.validate("password123")); // true
        System.out.println("Minimum 8 simvol ('pass'): " + minLengthValidator.validate("pass"));         // false

        // Rəqəm yoxlaması
        System.out.println("Yalnız rəqəmlər ('12345'): " + isNumericValidator.validate("12345"));   // true
        System.out.println("Yalnız rəqəmlər ('abc12'): " + isNumericValidator.validate("abc12")); // false

        // Email yoxlaması
        System.out.println("Email formatı ('test@example.com'): " + emailValidator.validate("test@example.com")); // true
        System.out.println("Email formatı ('test.example.com'): " + emailValidator.validate("test.example.com")); // false
    }
}