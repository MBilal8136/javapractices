
class StringExample {
    public static void main(String[] args) {
        String s = "Java";
        System.out.println(s.length()); // 4
        System.out.println(s.concat(" World")); // Java World
        System.out.println(s.toUpperCase()); // JAVA
        System.out.println(s.toLowerCase()); // java
        System.out.println(s.charAt(2)); // v
        System.out.println(s.indexOf('a')); // 1
        System.out.println(s.substring(0, 3)); // av

        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");
        System.out.println(sb); // Hello World
    }
}