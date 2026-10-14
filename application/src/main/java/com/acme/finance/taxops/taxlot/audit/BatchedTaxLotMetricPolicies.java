package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedTaxLotMetricPolicies {
    private BatchedTaxLotMetricPolicies() {}

    public static int batchedTaxLotMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static String batchedTaxLotMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
