package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.numbers.Numbers;

public final class CapitalCallAllocationPolicies {
    private CapitalCallAllocationPolicies() {}

    public static String capitalCallAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double capitalCallAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
