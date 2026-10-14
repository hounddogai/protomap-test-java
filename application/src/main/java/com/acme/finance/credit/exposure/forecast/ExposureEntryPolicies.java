package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.numbers.Numbers;

public final class ExposureEntryPolicies {
    private ExposureEntryPolicies() {}

    public static int exposureEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static double exposureEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.27;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
