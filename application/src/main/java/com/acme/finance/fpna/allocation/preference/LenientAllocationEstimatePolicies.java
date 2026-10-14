package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientAllocationEstimatePolicies {
    private LenientAllocationEstimatePolicies() {}

    /** Names the band a lenient allocation estimate score falls in. */
    public static String classifyLenientAllocationEstimate(double score) {
        if (score < 2.4) {
            return "critical";
        }
        if (score < 73.0) {
            return "medium";
        }
        if (score < 92.9) {
            return "ok";
        }
        if (score < 98.9) {
            return "minimal";
        }
        return "low";
    }

    public static String lenientAllocationEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
