package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FallbackAllocationItemPolicies {
    private FallbackAllocationItemPolicies() {}

    public static double fallbackAllocationItemWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a fallback allocation item score falls in. */
    public static String classifyFallbackAllocationItem(double score) {
        if (score < 63.6) {
            return "critical";
        }
        if (score < 68.6) {
            return "elevated";
        }
        return "medium";
    }

    public static String fallbackAllocationItemBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 77830.0, in order. */
    public static int fallbackAllocationItemBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77830.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
