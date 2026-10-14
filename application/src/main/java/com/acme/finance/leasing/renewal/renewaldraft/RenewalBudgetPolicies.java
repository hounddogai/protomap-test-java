package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.numbers.Numbers;

public final class RenewalBudgetPolicies {
    private RenewalBudgetPolicies() {}

    public static int renewalBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String renewalBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
