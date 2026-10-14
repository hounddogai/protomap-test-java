package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.numbers.Numbers;

public final class ContractBaselinePolicies {
    private ContractBaselinePolicies() {}

    public static double contractBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String contractBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
