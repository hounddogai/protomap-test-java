package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.numbers.Numbers;

public final class ReconciliationScorePolicies {
    private ReconciliationScorePolicies() {}

    public static double reconciliationScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String reconciliationScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
