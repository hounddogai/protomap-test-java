package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultCommitmentAuditPolicies {
    private DefaultCommitmentAuditPolicies() {}

    public static String defaultCommitmentAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double defaultCommitmentAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
