package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.numbers.Numbers;

public final class CappedApprovalChainCheckpointPolicies {
    private CappedApprovalChainCheckpointPolicies() {}

    public static int cappedApprovalChainCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static double cappedApprovalChainCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String cappedApprovalChainCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
