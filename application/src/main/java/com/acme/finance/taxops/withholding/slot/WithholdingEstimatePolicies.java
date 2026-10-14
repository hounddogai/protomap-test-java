package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.numbers.Numbers;

public final class WithholdingEstimatePolicies {
    private WithholdingEstimatePolicies() {}

    public static String withholdingEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a withholding estimate score falls in. */
    public static String classifyWithholdingEstimate(double score) {
        if (score < 28.3) {
            return "critical";
        }
        if (score < 54.8) {
            return "watch";
        }
        return "low";
    }
}
