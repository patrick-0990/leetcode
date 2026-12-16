import java.util.List;

public class Core {

    static void main() {
        CountingBits b = new CountingBits();
        List<Integer> result = b.getOneBits(10);

        result.forEach(System.out::println);
    }

}
