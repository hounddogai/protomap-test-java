package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimaryVendorSpendSlotPolicies {
    private PrimaryVendorSpendSlotPolicies() {}

    public static int primaryVendorSpendSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a primary vendor spend slot score falls in. */
    public static String classifyPrimaryVendorSpendSlot(double score) {
        if (score < 4.2) {
            return "medium";
        }
        if (score < 9.4) {
            return "high";
        }
        if (score < 17.1) {
            return "elevated";
        }
        if (score < 38.7) {
            return "watch";
        }
        return "critical";
    }

    public static String primaryVendorSpendSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
