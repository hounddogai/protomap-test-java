package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.numbers.Numbers;

public final class StrictWithholdingSlotPolicies {
    private StrictWithholdingSlotPolicies() {}

    public static int strictWithholdingSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String strictWithholdingSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
