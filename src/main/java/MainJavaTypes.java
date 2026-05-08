public class MainJavaTypes {
    public static void main(String[] args) {
        System.out.println("Hello java");
        System.out.println("Hello");
        System.out.println(" Java");
        int a = 5;//a-> [][][][]
        byte b = 127;//b-> []
        short c = 34;//c-> [][] 32767
        char n = '#';// n-> [][] ascii
        long m = 2149000000L;//m-> [][][][][][][][]
        //дроби
        double t = 34.8; //t-> [][][][][][][][]
        float g = 3.8f;// g-> [][][][]
        boolean x = true;//x-> []
        //referecnce type
        String s = "Hello Java";
        int k = 8;
        int h = k;
        /*
        k-> [][][][8]
        h-> [][][][8]
         */
        String str = "Hello";
        String str1 = str;
        String str2 = str1;
        System.out.println(str2);
        System.out.println(k+h*t);
        /*
        str -> ["Hello"]
        str1->["Hello"]
        str2->["Hello"]


         */
    }
}
