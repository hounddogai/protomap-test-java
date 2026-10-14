package com.acme.finance.revrec.contract.batch;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LenientContractTargetPolicies {
    private LenientContractTargetPolicies() {}

    public static int lenientContractTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static double lenientContractTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.57;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a lenient contract target score falls in. */
    public static String classifyLenientContractTarget(double score) {
        if (score < 48.5) {
            return "medium";
        }
        if (score < 49.8) {
            return "ok";
        }
        if (score < 93.0) {
            return "low";
        }
        if (score < 97.8) {
            return "critical";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 32442.0, in order. */
    public static int lenientContractTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 32442.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
