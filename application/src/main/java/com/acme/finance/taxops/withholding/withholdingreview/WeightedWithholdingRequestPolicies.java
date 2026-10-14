package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedWithholdingRequestPolicies {
    private WeightedWithholdingRequestPolicies() {}

    public static String weightedWithholdingRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int weightedWithholdingRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
