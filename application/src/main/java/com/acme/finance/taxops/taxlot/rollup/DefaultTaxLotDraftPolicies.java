package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultTaxLotDraftPolicies {
    private DefaultTaxLotDraftPolicies() {}

    public static int defaultTaxLotDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static String defaultTaxLotDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double defaultTaxLotDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.04;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
