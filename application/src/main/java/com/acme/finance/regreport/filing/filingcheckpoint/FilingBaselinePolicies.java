package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.numbers.Numbers;

public final class FilingBaselinePolicies {
    private FilingBaselinePolicies() {}

    public static String filingBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double filingBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
