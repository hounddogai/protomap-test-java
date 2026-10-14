package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimaryAllocationAdjustmentPolicies {
    private PrimaryAllocationAdjustmentPolicies() {}

    public static String primaryAllocationAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a primary allocation adjustment score falls in. */
    public static String classifyPrimaryAllocationAdjustment(double score) {
        if (score < 5.5) {
            return "high";
        }
        if (score < 29.3) {
            return "watch";
        }
        if (score < 29.5) {
            return "ok";
        }
        if (score < 32.5) {
            return "minimal";
        }
        return "medium";
    }
}
