package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.numbers.Numbers;

public final class TaxLotSnapshotPolicies {
    private TaxLotSnapshotPolicies() {}

    public static int taxLotSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String taxLotSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a tax lot snapshot score falls in. */
    public static String classifyTaxLotSnapshot(double score) {
        if (score < 9.3) {
            return "low";
        }
        if (score < 10.6) {
            return "high";
        }
        if (score < 52.6) {
            return "ok";
        }
        return "watch";
    }
}
