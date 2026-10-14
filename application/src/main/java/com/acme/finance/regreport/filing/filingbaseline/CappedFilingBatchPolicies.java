package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.numbers.Numbers;

public final class CappedFilingBatchPolicies {
    private CappedFilingBatchPolicies() {}

    public static double cappedFilingBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String cappedFilingBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
