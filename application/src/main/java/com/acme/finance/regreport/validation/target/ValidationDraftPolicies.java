package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.numbers.Numbers;

public final class ValidationDraftPolicies {
    private ValidationDraftPolicies() {}

    public static String validationDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int validationDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
