package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LenientCovenantBaselinePolicies {
    private LenientCovenantBaselinePolicies() {}

    /** Names the band a lenient covenant baseline score falls in. */
    public static String classifyLenientCovenantBaseline(double score) {
        if (score < 15.8) {
            return "ok";
        }
        if (score < 48.1) {
            return "watch";
        }
        if (score < 49.8) {
            return "high";
        }
        if (score < 54.0) {
            return "critical";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 77784.0, in order. */
    public static int lenientCovenantBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77784.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double lenientCovenantBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
