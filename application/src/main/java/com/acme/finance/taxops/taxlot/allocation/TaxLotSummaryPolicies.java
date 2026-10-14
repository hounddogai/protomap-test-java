package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.numbers.Numbers;

public final class TaxLotSummaryPolicies {
    private TaxLotSummaryPolicies() {}

    public static String taxLotSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int taxLotSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
