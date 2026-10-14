package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ManualRemeasurementPolicyPolicies {
    private ManualRemeasurementPolicyPolicies() {}

    public static int manualRemeasurementPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 83650.0, in order. */
    public static int manualRemeasurementPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 83650.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String manualRemeasurementPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
