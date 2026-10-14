package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.numbers.Numbers;

public final class CappedFilingAllocationPolicies {
    private CappedFilingAllocationPolicies() {}

    public static String cappedFilingAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a capped filing allocation score falls in. */
    public static String classifyCappedFilingAllocation(double score) {
        if (score < 86.0) {
            return "high";
        }
        if (score < 86.5) {
            return "minimal";
        }
        return "critical";
    }
}
