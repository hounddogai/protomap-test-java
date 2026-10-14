package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class DefaultPurchaseCardPreferencePolicies {
    private DefaultPurchaseCardPreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 94503.0, in order. */
    public static int defaultPurchaseCardPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94503.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int defaultPurchaseCardPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String defaultPurchaseCardPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a default purchase card preference score falls in. */
    public static String classifyDefaultPurchaseCardPreference(double score) {
        if (score < 4.0) {
            return "watch";
        }
        if (score < 73.7) {
            return "critical";
        }
        if (score < 75.5) {
            return "ok";
        }
        if (score < 88.7) {
            return "elevated";
        }
        return "minimal";
    }
}
