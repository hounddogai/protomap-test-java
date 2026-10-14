package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalNavPolicyPolicies {
    private RegionalNavPolicyPolicies() {}

    public static int regionalNavPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static String regionalNavPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double regionalNavPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 84684.0, in order. */
    public static int regionalNavPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84684.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
