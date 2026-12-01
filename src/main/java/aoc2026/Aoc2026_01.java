import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

void main() throws IOException {

    var map = new HashMap<String, Integer>();
    URL input = Thread.currentThread().getContextClassLoader().getResource("input_01");
    try(BufferedReader br = new BufferedReader(new InputStreamReader(input.openStream()))) {
        String line;
        while((line = br.readLine()) != null) {
            map.compute(line, (_, v) -> v == null ? 1 : v + 1);
        }
    }

    int max = multiply3(map, Map.Entry.comparingByValue(Comparator.reverseOrder()));
    IO.println("Max: " + max);

    int min = multiply3(map, Map.Entry.comparingByValue());
    IO.println("Min: " + min);
}

static int multiply3(HashMap<String, Integer> map, Comparator<Map.Entry<String, Integer>> comparator) {
    return map.entrySet().stream()
            .sorted(comparator)
            .limit(3)
            .mapToInt(e -> Integer.parseInt(e.getKey()))
            .reduce(1, (left, right) -> left * right);
}