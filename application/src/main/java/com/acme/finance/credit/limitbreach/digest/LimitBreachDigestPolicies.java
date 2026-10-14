package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LimitBreachDigestPolicies {
    private LimitBreachDigestPolicies() {}

    /** Counts how many amounts fit in a budget of 18517.0, in order. */
    public static int limitBreachDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18517.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a limit breach digest score falls in. */
    public static String classifyLimitBreachDigest(double score) {
        if (score < 13.7) {
            return "minimal";
        }
        if (score < 27.6) {
            return "watch";
        }
        if (score < 52.9) {
            return "critical";
        }
        return "elevated";
    }

    public static int limitBreachDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static double limitBreachDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.67;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
