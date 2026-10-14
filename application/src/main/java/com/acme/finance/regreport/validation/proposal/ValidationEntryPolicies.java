package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class ValidationEntryPolicies {
    private ValidationEntryPolicies() {}

    public static String validationEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int validationEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a validation entry score falls in. */
    public static String classifyValidationEntry(double score) {
        if (score < 81.8) {
            return "elevated";
        }
        if (score < 93.4) {
            return "low";
        }
        return "critical";
    }
}
