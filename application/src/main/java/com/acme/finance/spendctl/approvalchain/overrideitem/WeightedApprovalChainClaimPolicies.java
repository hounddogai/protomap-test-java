package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedApprovalChainClaimPolicies {
    private WeightedApprovalChainClaimPolicies() {}

    public static double weightedApprovalChainClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.52;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String weightedApprovalChainClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
