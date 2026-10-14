package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.numbers.Numbers;

public final class ReconciliationProfilePolicies {
    private ReconciliationProfilePolicies() {}

    public static String reconciliationProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int reconciliationProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
