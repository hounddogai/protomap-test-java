package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.numbers.Numbers;

public final class ValidationRequestPolicies {
    private ValidationRequestPolicies() {}

    public static int validationRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static String validationRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
