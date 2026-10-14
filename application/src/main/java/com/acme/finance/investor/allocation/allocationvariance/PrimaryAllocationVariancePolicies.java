package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimaryAllocationVariancePolicies {
    private PrimaryAllocationVariancePolicies() {}

    public static String primaryAllocationVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a primary allocation variance score falls in. */
    public static String classifyPrimaryAllocationVariance(double score) {
        if (score < 6.7) {
            return "low";
        }
        if (score < 13.4) {
            return "ok";
        }
        return "watch";
    }
}
