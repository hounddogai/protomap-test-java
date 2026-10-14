package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.numbers.Numbers;

public final class VendorSpendBudgetPolicies {
    private VendorSpendBudgetPolicies() {}

    public static String vendorSpendBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int vendorSpendBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
