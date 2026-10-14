package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CovenantCyclePolicies {
    private CovenantCyclePolicies() {}

    public static double covenantCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a covenant cycle score falls in. */
    public static String classifyCovenantCycle(double score) {
        if (score < 15.1) {
            return "high";
        }
        if (score < 71.7) {
            return "critical";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 73294.0, in order. */
    public static int covenantCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 73294.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String covenantCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
