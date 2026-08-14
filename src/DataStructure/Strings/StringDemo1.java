package DataStructure.Strings;

public class StringDemo1 {
    static String name = "Ajay Pal";

    public static void main(String[] args) {

        StringDemo1 str1=new StringDemo1();
        System.out.println(StringDemo1.name);
        // String Example
        String str = "Hello";
        System.out.println("Original String: " + str);

        // Concatenating a new string to the original string
        str = str + " World";
        System.out.println("Modified String (using String): " + str);

        // StringBuffer Example
        StringBuffer stringBuffer = new StringBuffer("Hello");
        System.out.println("Original StringBuffer: " + stringBuffer);

        // Appending a new string to the original StringBuffer
        stringBuffer.append(" World");
        System.out.println("Modified StringBuffer: " + stringBuffer);

        // StringBuilder Example
        StringBuilder stringBuilder = new StringBuilder("Hello");
        System.out.println("Original StringBuilder: " + stringBuilder);

        // Appending a new string to the original StringBuilder
        stringBuilder.append(" World");
        System.out.println("Modified StringBuilder: " + stringBuilder);
    }
}
