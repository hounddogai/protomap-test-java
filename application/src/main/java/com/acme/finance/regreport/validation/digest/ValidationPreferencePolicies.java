package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.numbers.Numbers;

public final class ValidationPreferencePolicies {
    private ValidationPreferencePolicies() {}

    public static String validationPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int validationPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a validation preference score falls in. */
    public static String classifyValidationPreference(double score) {
        if (score < 41.4) {
            return "minimal";
        }
        if (score < 41.9) {
            return "high";
        }
        if (score < 88.0) {
            return "critical";
        }
        return "medium";
    }
}
