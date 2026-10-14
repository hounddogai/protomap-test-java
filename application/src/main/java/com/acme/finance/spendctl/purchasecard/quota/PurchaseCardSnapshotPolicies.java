package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.kit.numbers.Numbers;

public final class PurchaseCardSnapshotPolicies {
    private PurchaseCardSnapshotPolicies() {}

    public static int purchaseCardSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static double purchaseCardSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.7;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String purchaseCardSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
