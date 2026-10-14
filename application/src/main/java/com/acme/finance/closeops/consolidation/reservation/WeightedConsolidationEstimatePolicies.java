package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedConsolidationEstimatePolicies {
    private WeightedConsolidationEstimatePolicies() {}

    public static String weightedConsolidationEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int weightedConsolidationEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
