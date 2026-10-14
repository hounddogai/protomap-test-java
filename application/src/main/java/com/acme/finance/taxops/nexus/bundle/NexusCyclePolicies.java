package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class NexusCyclePolicies {
    private NexusCyclePolicies() {}

    /** Counts how many amounts fit in a budget of 11634.0, in order. */
    public static int nexusCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11634.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a nexus cycle score falls in. */
    public static String classifyNexusCycle(double score) {
        if (score < 28.0) {
            return "low";
        }
        if (score < 57.0) {
            return "minimal";
        }
        if (score < 94.9) {
            return "elevated";
        }
        return "critical";
    }

    public static double nexusCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.86;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String nexusCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
