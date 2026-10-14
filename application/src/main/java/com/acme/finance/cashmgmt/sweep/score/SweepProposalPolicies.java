package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.numbers.Numbers;

public final class SweepProposalPolicies {
    private SweepProposalPolicies() {}

    public static int sweepProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static double sweepProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
