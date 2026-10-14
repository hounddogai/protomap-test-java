package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientFundBatchPolicies {
    private LenientFundBatchPolicies() {}

    public static String lenientFundBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double lenientFundBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
