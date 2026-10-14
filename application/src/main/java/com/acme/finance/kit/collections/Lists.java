package com.acme.finance.kit.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;

public final class Lists {
    private Lists() {}

    /** Returns the items keep accepts, in order. */
    public static <T> List<T> filter(List<T> items, Predicate<T> keep) {
        List<T> out = new ArrayList<>();
        for (T item : items) {
            if (keep.test(item)) {
                out.add(item);
            }
        }
        return out;
    }

    public static <T> Map<String, Integer> countBy(List<T> items, Function<T, String> key) {
        Map<String, Integer> counts = new HashMap<>();
        for (T item : items) {
            counts.merge(key.apply(item), 1, Integer::sum);
        }
        return counts;
    }

    /** Groups items by key, keeping each group in input order. */
    public static <T> Map<String, List<T>> groupBy(List<T> items, Function<T, String> key) {
        Map<String, List<T>> groups = new HashMap<>();
        for (T item : items) {
            groups.computeIfAbsent(key.apply(item), ignored -> new ArrayList<>()).add(item);
        }
        return groups;
    }

    public static <T> Optional<T> first(List<T> items, Predicate<T> pred) {
        for (T item : items) {
            if (pred.test(item)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    public static <T> boolean anyMatch(List<T> items, Predicate<T> pred) {
        for (T item : items) {
            if (pred.test(item)) {
                return true;
            }
        }
        return false;
    }

    public static <T> boolean allMatch(List<T> items, Predicate<T> pred) {
        for (T item : items) {
            if (!pred.test(item)) {
                return false;
            }
        }
        return true;
    }

    public static <T> double sumBy(List<T> items, ToDoubleFunction<T> measure) {
        double total = 0.0;
        for (T item : items) {
            total += measure.applyAsDouble(item);
        }
        return total;
    }

    /** Splits items into batches of at most size, the last one shorter. */
    public static <T> List<List<T>> chunk(List<T> items, int size) {
        List<List<T>> chunks = new ArrayList<>();
        if (size <= 0) {
            return chunks;
        }
        List<T> current = new ArrayList<>();
        for (T item : items) {
            current.add(item);
            if (current.size() == size) {
                chunks.add(current);
                current = new ArrayList<>();
            }
        }
        if (!current.isEmpty()) {
            chunks.add(current);
        }
        return chunks;
    }

    /** Returns a copy of items ordered by score, highest first. The sort is stable. */
    public static <T> List<T> sortedBy(List<T> items, ToDoubleFunction<T> score) {
        List<T> sorted = new ArrayList<>(items);
        for (int i = 0; i < sorted.size(); i++) {
            int j = i;
            while (j > 0 && score.applyAsDouble(sorted.get(j - 1)) < score.applyAsDouble(sorted.get(j))) {
                T swap = sorted.get(j);
                sorted.set(j, sorted.get(j - 1));
                sorted.set(j - 1, swap);
                j = j - 1;
            }
        }
        return sorted;
    }

    /** Drops repeated values, keeping the first of each. */
    public static List<String> uniqueStrings(List<String> values) {
        Map<String, Boolean> seen = new HashMap<>();
        List<String> out = new ArrayList<>();
        for (String value : values) {
            if (seen.containsKey(value)) {
                continue;
            }
            seen.put(value, true);
            out.add(value);
        }
        return out;
    }

    public static <T> List<T> take(List<T> items, int count) {
        List<T> out = new ArrayList<>();
        for (T item : items) {
            if (out.size() >= count) {
                break;
            }
            out.add(item);
        }
        return out;
    }
}
