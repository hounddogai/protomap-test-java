package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class EliminationPolicyPolicies {
    private EliminationPolicyPolicies() {}

    public static String eliminationPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int eliminationPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a elimination policy score falls in. */
    public static String classifyEliminationPolicy(double score) {
        if (score < 17.8) {
            return "high";
        }
        if (score < 29.6) {
            return "watch";
        }
        if (score < 32.8) {
            return "low";
        }
        if (score < 99.7) {
            return "ok";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 19343.0, in order. */
    public static int eliminationPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19343.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
