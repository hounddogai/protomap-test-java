package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.numbers.Numbers;

public final class GlobalFilingBatchPolicies {
    private GlobalFilingBatchPolicies() {}

    public static String globalFilingBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a global filing batch score falls in. */
    public static String classifyGlobalFilingBatch(double score) {
        if (score < 3.5) {
            return "high";
        }
        if (score < 14.7) {
            return "critical";
        }
        return "watch";
    }
}
