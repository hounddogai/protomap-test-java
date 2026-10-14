package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.numbers.Numbers;

public final class TaxLotPlanPolicies {
    private TaxLotPlanPolicies() {}

    public static String taxLotPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int taxLotPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
