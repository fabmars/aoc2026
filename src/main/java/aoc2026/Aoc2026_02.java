import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.HashMap;


static String pattern = "roygbv";

void main() throws IOException {

    URL input = Thread.currentThread().getContextClassLoader().getResource("input_02");
    String program = new BufferedReader(new InputStreamReader(input.openStream())).readLine();

    part1(program);
    part2(program);
}

static void part1(String program) {
    int distance = 0;
    char prev = 'r';
    for (char cur : program.toCharArray()) {
        distance += distance(prev, cur);
        prev = cur;
    }
    IO.println("distance: " + distance);
}

static void part2(String program) {
    var counts = new HashMap<Character, Integer>();
    program.chars().forEach(c -> counts.compute((char)c, (_, v) -> v == null ? 1 : v + 1));

    int distance = 0;
    char prev = 'r';
    for (int i = 0; i < program.length(); i++) {
        for (int shift = pattern.length(); shift >= 0; shift--) {
            char candidate = shift(prev, shift);
            Integer remaining = counts.get(candidate);
            if(remaining != null && remaining > 0) {
                distance += distance(prev, candidate);
                prev = candidate;
                counts.put(candidate, remaining - 1);
                break;
            }
        }
    }

    IO.println("rearranged: " + distance);
}


static String doublePattern  = pattern + pattern;
static char shift(char c, int shift) {
    // return pattern.charAt((pattern.indexOf(c)+shift) % pattern.length());
    return doublePattern.charAt((pattern.indexOf(c)+shift));
}

static int distance(char from, char to) {
    // return from == to
    //        ? pattern.length()
    //        : (pattern.indexOf(to) - pattern.indexOf(from) + pattern.length()) % pattern.length();

    int iFrom = pattern.indexOf(from);
    int iTo = doublePattern.indexOf(to, iFrom+1);
    return  iTo - iFrom;
}


