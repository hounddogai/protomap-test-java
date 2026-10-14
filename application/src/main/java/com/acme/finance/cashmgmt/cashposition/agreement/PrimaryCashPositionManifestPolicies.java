package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PrimaryCashPositionManifestPolicies {
    private PrimaryCashPositionManifestPolicies() {}

    /** Counts how many amounts fit in a budget of 25648.0, in order. */
    public static int primaryCashPositionManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 25648.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String primaryCashPositionManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a primary cash position manifest score falls in. */
    public static String classifyPrimaryCashPositionManifest(double score) {
        if (score < 32.6) {
            return "high";
        }
        if (score < 90.2) {
            return "medium";
        }
        return "critical";
    }

    public static double primaryCashPositionManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.77;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
