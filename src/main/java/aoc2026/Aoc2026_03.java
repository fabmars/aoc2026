import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


void main() throws IOException {
    var builder = new Forest.Builder();
    URL input = Thread.currentThread().getContextClassLoader().getResource("input_03");
    try(BufferedReader br = new BufferedReader(new InputStreamReader(input.openStream()))) {
        String line;
        while((line = br.readLine()) != null) {
            builder.add(new Row(line));
        }
    }
    Forest forest = builder.build();

    IO.println("Squares: " + part1(forest));
    IO.println("Rotated: " + part2(forest));
}

static int part1(Forest forest) {
    int squares = 0;
    for (Point point : forest.points) {
        for (Point shifts : forest.getShifts(point)) {
            if(point.isSquare(shifts)
            && forest.contains(new Point(shifts.col, point.row))
            && forest.contains(new Point(point.col, shifts.row))) {
                squares++;
            }
        }
    }
    return squares;
}

/**
 * Idea is: take 2 trees distant by (dx, dy) (positive).
 * Are there 2 trees at (-dy, dx) from each of those 2 points ?
 * Only issue; it doesn't work with straight squares, but we already know how many there are :)
 */
static int part2(Forest forest) {
    int squares = part1(forest); // actual squares (dy = 0 for them, not applicable to what's below)

    for (Point tree : forest.points) {
        for (Point shifts : forest.getShifts(tree)) {
            Vec diff = tree.to(shifts);
            if(forest.contains(new Point(tree.col-diff.rows, tree.row+diff.cols))
            && forest.contains(new Point(shifts.col-diff.rows, shifts.row+diff.cols))) {
                squares++;
            }
        }
    }
    return squares;
}


static class Forest {
    List<Row> rows;
    Set<Point> points;

    Forest(List<Row> rows) {
        this.rows = rows;

        int size = rows.size();
        this.points = HashSet.newHashSet(size * size);

        int r = 0;
        for (Row row : rows) {
            for (int c : row.indexes) {
                points.add(new Point(c, r));
            }
            r++;
        }
    }

    Set<Point> getShifts(Point p) {
        return points.stream().filter(point -> point.row > p.row && point.col > p.col).collect(Collectors.toSet());
    }

    public boolean contains(Point point) {
        return points.contains(point);
    }

    static class Builder {
        List<Row> rows = new LinkedList<>();

        void add(Row row) {
            rows.add(row);
        }

        Forest build() {
            return new Forest(rows);
        }
    }
}

static class Row {
    char[] trees;
    int[] indexes;

    public Row(String trees) {
        this.trees = trees.toCharArray();

        var builder = IntStream.builder();
        for (int c = 0; c < this.trees.length; c++) {
            if(isTree(c)) {
                builder.add(c);
            }
        }
        this.indexes = builder.build().toArray();
    }

    boolean isTree(int col) {
        return isTree(trees[col]);
    }

    static boolean isTree(char c) {
        return c == '#';
    }
}

record Point(int col, int row) {
    boolean isSquare(Point point) {
        return Math.abs(point.row - row) == Math.abs(point.col - col);
    }

    Vec to(Point point) {
        return new Vec(point.col - col, point.row - row);
    }
}

record Vec(int cols, int rows) {}



