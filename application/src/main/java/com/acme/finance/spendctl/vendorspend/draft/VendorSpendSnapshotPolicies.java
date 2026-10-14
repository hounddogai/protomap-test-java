package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.numbers.Numbers;

public final class VendorSpendSnapshotPolicies {
    private VendorSpendSnapshotPolicies() {}

    /** Names the band a vendor spend snapshot score falls in. */
    public static String classifyVendorSpendSnapshot(double score) {
        if (score < 37.0) {
            return "elevated";
        }
        if (score < 45.9) {
            return "minimal";
        }
        if (score < 87.0) {
            return "high";
        }
        if (score < 95.4) {
            return "watch";
        }
        return "low";
    }

    public static String vendorSpendSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
