import java.util.ArrayList;
import java.util.List;

public class CountingBits {

    static class RecursionResult{
        String bits;
        List<Integer> positions;

        public RecursionResult(String bits, List<Integer> positions){
            this.bits = bits;
            this.positions = positions;
        }
    }

    //@return -> a list which position 0 = total of 1 bits, followed by their positions in MSB -> LSB;
    //and the index: size - 1 returns the decimal number binary representation;

    public List<Integer> getOneBits(int n){
        RecursionResult recursionResult = getOneBitsRecursive(n, 0);

        List<Integer> result = new ArrayList<>(List.of(recursionResult.positions.size()));

        List<Integer> positions = new ArrayList<>();
        int size = recursionResult.bits.length();

        recursionResult.positions.forEach(bitPos -> {
            positions.add(size - 1 - bitPos);
        });

        result.addAll(positions);
        result.add(Integer.valueOf(recursionResult.bits));


        return result;
    }

    private RecursionResult getOneBitsRecursive(int n, int currentPos) {

        if(n == 0){
            return new RecursionResult("", new ArrayList<>());
        }

        int currentBit = n % 2;
        RecursionResult recursionResult = getOneBitsRecursive(n / 2, currentPos + 1);

        String currentBitString = String.valueOf(currentBit);
        String fullBits = recursionResult.bits + currentBitString;


        if (currentBit == 1) {
            recursionResult.positions.add(currentPos);
        }

        return new RecursionResult(fullBits, recursionResult.positions);

    }

}

//patrick0990
