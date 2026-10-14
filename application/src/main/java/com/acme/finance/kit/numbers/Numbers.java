package com.acme.finance.kit.numbers;

import java.util.ArrayList;
import java.util.List;

public final class Numbers {
    private Numbers() {}

    public static int clamp(int value, int low, int high) {
        if (value < low) {
            return low;
        }
        if (value > high) {
            return high;
        }
        return value;
    }

    public static double clampFloat(double value, double low, double high) {
        return Math.min(Math.max(value, low), high);
    }

    /** Returns part as a percentage of whole, rounded to two places, and 0 when whole is 0. */
    public static double percent(double part, double whole) {
        if (whole == 0.0) {
            return 0.0;
        }
        return Math.round(part / whole * 100.0 * 100.0) / 100.0;
    }

    public static double roundTo(double value, double step) {
        if (step <= 0.0) {
            return value;
        }
        return Math.floor(value / step + 0.5) * step;
    }

    public static double mean(List<Double> values) {
        if (values.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (double value : values) {
            total += value;
        }
        return total / (double) values.size();
    }

    /** Returns the values in ascending order, leaving the input as it was. */
    public static List<Double> sortedFloats(List<Double> values) {
        List<Double> sorted = new ArrayList<>(values);
        for (int i = 0; i < sorted.size(); i++) {
            for (int k = 0; k < sorted.size() - i - 1; k++) {
                if (sorted.get(k) > sorted.get(k + 1)) {
                    double swap = sorted.get(k);
                    sorted.set(k, sorted.get(k + 1));
                    sorted.set(k + 1, swap);
                }
            }
        }
        return sorted;
    }

    /** Returns the p-th percentile by the nearest-rank method. */
    public static double percentile(List<Double> values, double p) {
        if (values.isEmpty()) {
            return 0.0;
        }
        List<Double> sorted = sortedFloats(values);
        int rank = (int) (p / 100.0 * (double) (sorted.size() - 1));
        return sorted.get(clamp(rank, 0, sorted.size() - 1));
    }

    public static double weightedMean(List<Double> values, List<Double> weights) {
        if (values.size() != weights.size()) {
            throw new IllegalStateException(String.format("got %s values but %s weights", values.size(), weights.size()));
        }
        double sum = 0.0;
        double weight = 0.0;
        for (int i = 0; i < values.size(); i++) {
            sum += values.get(i) * weights.get(i);
            weight += weights.get(i);
        }
        if (weight == 0.0) {
            return 0.0;
        }
        return sum / weight;
    }

    public static double growthRate(double previous, double current) {
        if (previous == 0.0) {
            return 0.0;
        }
        return Math.round((current - previous) / Math.abs(previous) * 100.0) / 100.0;
    }
}
