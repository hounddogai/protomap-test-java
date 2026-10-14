package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AmortizationDigestPolicies {
    private AmortizationDigestPolicies() {}

    /** Names the band a amortization digest score falls in. */
    public static String classifyAmortizationDigest(double score) {
        if (score < 6.7) {
            return "minimal";
        }
        if (score < 16.6) {
            return "ok";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 88458.0, in order. */
    public static int amortizationDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 88458.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double amortizationDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
