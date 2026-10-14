package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class GlobalLeaseManifestPolicies {
    private GlobalLeaseManifestPolicies() {}

    /** Counts how many amounts fit in a budget of 57646.0, in order. */
    public static int globalLeaseManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57646.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String globalLeaseManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int globalLeaseManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
