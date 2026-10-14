package com.acme.finance.revrec.billing.target;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultBillingSnapshotPolicies {
    private DefaultBillingSnapshotPolicies() {}

    public static double defaultBillingSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a default billing snapshot score falls in. */
    public static String classifyDefaultBillingSnapshot(double score) {
        if (score < 48.5) {
            return "medium";
        }
        if (score < 95.3) {
            return "high";
        }
        if (score < 97.7) {
            return "elevated";
        }
        if (score < 97.9) {
            return "watch";
        }
        return "ok";
    }
}
