package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.numbers.Numbers;

public final class DeferralSnapshotPolicies {
    private DeferralSnapshotPolicies() {}

    public static double deferralSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.38;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int deferralSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static String deferralSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
