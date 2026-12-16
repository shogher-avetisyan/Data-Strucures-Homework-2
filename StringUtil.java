import java.util.Scanner;

public class StringUtil {

    // 1.1 Գրել method,  որը  կատարում է String concatenation  տվյալ պարամետրով․
    public static String concat(String first, String second) {
        return first + second;
    }

    // 1.2
    public static String concat(int first, int second, String third) {
        return first + second + third;
    }

    // 1.3
    public static String concat(String first, int second, String third) {
        return first + second + third;
    }

    // 1.4
    public static String concat(String first, int second, int third, String fourth) {
        return first + second + third + fourth;
    }

    // 2 Գրել method,  որը  ստանում է String պարամետր և
    // տպում է ամեն դատարկ  սիվոլից նոր տողում օգտագործելով  String Literal ( \t, \b ….)․
    public static void printNewLineBySpace(String line) {
        if (line == null) {
            System.out.println("null");
            return;
        }
        String[] parts = line.split(" ");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            result.append(parts[i]);
            if (i < parts.length - 1) {
                result.append("\n");
            }
        }
        System.out.println(result);
    }

    // 3 Գրել method (reverse), որը  շուռ է տալիս String
    public static String reverse(String line) {
        if (line == null) {
            return null;
        }
        return new StringBuilder(line).reverse().toString();
    }

    // 4 Գրել method, որը ստուգում է թե քանի անգամ է տրված տեքստում հանդիպել token ենթատողը.
    public static int countSubString(String line, String token) {
        if (line == null || token == null || token.isEmpty()) {
            return 0;
        }
        int count = 0;
        int index = 0;
        while ((index = line.indexOf(token, index)) != -1) {
            count++;
            index += token.length();
        }
        return count;
    }

    // 5 Գրել method, որը  տեքստը սարքում է մեծատառերով գրված, օգտագործելով String.
    //    Նույնը  խնդիրը   StringBuilder-ով
    public static String toUpperCaseString(String line) {
        if (line == null) {
            return null;
        }
        return line.toUpperCase();
    }

    // 5 (StringBuilder)
    public static StringBuilder toUpperCaseStringBuilder(StringBuilder builder) {
        if (builder == null) {
            return null;
        }
        for (int i = 0; i < builder.length(); i++) {
            builder.setCharAt(i, Character.toUpperCase(builder.charAt(i)));
        }
        return builder;
    }

    // 6 Գրել method, որը console-ից կարդում է 20 երկարությամբ սիմվոլների տող ,
    // տպում այն եթե տողի   երկարությունը պակաս է 20 ից ապա պետք է տողը լռացնենք պակաս սիմվոլների փոխարեն գրելով «*» սիմվոլը.
    public static String readAndPadTo20(Scanner scanner) {
        final int targetLength = 20;
        String input = scanner.nextLine();
        if (input.length() > targetLength) {
            input = input.substring(0, targetLength);
        }
        StringBuilder sb = new StringBuilder(input);
        while (sb.length() < targetLength) {
            sb.append('*');
        }
        String result = sb.toString();
        System.out.println(result);
        return result;
    }

    // 7 (String) . Գրել method, որը տրված տեքստից հեռացնում է բոլոր « a »  սիմվոլները. Նույնը խնդիրը  StringBuilder-ով
    public static String removeCharA(String line) {
        if (line == null) {
            return null;
        }
        return line.replace("a", "");
    }

    // 7 (StringBuilder)
    public static StringBuilder removeCharA(StringBuilder builder) {
        if (builder == null) {
            return null;
        }
        for (int i = builder.length() - 1; i >= 0; i--) {
            if (builder.charAt(i) == 'a') {
                builder.deleteCharAt(i);
            }
        }
        return builder;
    }

    // 8 Գրել method, որը տրված տեքստում բոլոր « a »  սիմվոլները փոխարինում է « * » , օգտագործելով String
    public static String replaceCharAWithStar(String line) {
        if (line == null) {
            return null;
        }
        return line.replace('a', '*');
    }

    // 9 Գրել method, որը գտնում է տեքստում ամենաերկար բառը, տեքստում բառերը անջատված են իրարից պռոբելով.
    public static String findLongestWord(String line) {
        if (line == null || line.trim().isEmpty()) {
            return "";
        }
        String[] words = line.split(" ");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    // 10 Գրել method, որը գտնում է թե, որերորդ ինդեքսում է առաջին անգամ հանդիպել String c  սիմվոլը.
    public static int findFirstIndex(String line, String target) {
        if (line == null || target == null) {
            return -1;
        }
        return line.indexOf(target);
    }

    // 11 (String) Գրել method, որը գտնում և տպում է տրված տողի սկզբից մինչև n-րդ ինդեքսը պարունակող ենթատողը,
    // օգտագործելով String. Նույնը խնդիրը  StringBuilder-ով
    public static void printSubLine(String line, int n) {
        if (line == null || n < 0) {
            System.out.println();
            return;
        }
        int endExclusive = Math.min(n + 1, line.length());
        System.out.println(line.substring(0, endExclusive));
    }

    // 11 (StringBuilder)
    public static void printSubLine(StringBuilder line, int n) {
        if (line == null || n < 0) {
            System.out.println();
            return;
        }
        int endExclusive = Math.min(n + 1, line.length());
        System.out.println(line.substring(0, endExclusive));
    }

    // 12 Գրել method, որը ստուգում է թե արդյոք  տրված  String պարամետրը  դատարկ և null չէ․
    public static boolean isNotNullOrEmpty(String line) {
        return line != null && !line.isEmpty();
    }

    // 13 Գրել method, որը տրոհում է նախադսությունը ըստ  ‘,’   և գտում ամեներկար բառը ․
    public static String findLongestByComma(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            return "";
        }
        String[] parts = sentence.split(",");
        String longest = "";
        for (String part : parts) {
            String trimmed = part.trim();
            if (trimmed.length() > longest.length()) {
                longest = trimmed;
            }
        }
        return longest;
    }


    static void main() {
        String sampleText = "We are living in an yellow submarine. We don't  have anything";

        // 1.1
        System.out.println(concat("hello", "world"));
        // 1.2
        System.out.println(concat(1, 2, "hello"));
        // 1.3
        System.out.println(concat("1", 2, "hello"));
        // 1.4
        System.out.println(concat("hello", 1, 2, "world"));

        // 2
        printNewLineBySpace("We are living in");

        // 3
        System.out.println(reverse("sample"));

        // 4
        System.out.println(countSubString(sampleText, "in"));

        // 5
        System.out.println(toUpperCaseString("hello world"));
        System.out.println(toUpperCaseStringBuilder(new StringBuilder("hello world")));

        // 6
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text (up to 20 chars): ");
        String padded = readAndPadTo20(scanner);
        System.out.println(padded);

        // 7
        System.out.println(removeCharA(sampleText));
        System.out.println(removeCharA(new StringBuilder(sampleText)));

        // 8
        System.out.println(replaceCharAWithStar(sampleText));

        // 9
        System.out.println(findLongestWord(sampleText));

        // 10
        System.out.println("index " + findFirstIndex(sampleText, "a"));

        // 11
        printSubLine(sampleText, 10);
        printSubLine(new StringBuilder(sampleText), 10);

        // 12
        String nullText = null;
        System.out.println(isNotNullOrEmpty("hello"));
        System.out.println(isNotNullOrEmpty(""));
        System.out.println(isNotNullOrEmpty(nullText));

        // 13
        String commaText = "We, are, living, in an, yellow, submarine, We don't,  have anything";
        System.out.println(findLongestByComma(commaText));

        scanner.close();
    }
}
