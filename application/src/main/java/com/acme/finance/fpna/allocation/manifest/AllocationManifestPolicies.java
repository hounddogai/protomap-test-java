package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.numbers.Numbers;

public final class AllocationManifestPolicies {
    private AllocationManifestPolicies() {}

    public static double allocationManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int allocationManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Names the band a allocation manifest score falls in. */
    public static String classifyAllocationManifest(double score) {
        if (score < 36.1) {
            return "ok";
        }
        if (score < 73.2) {
            return "low";
        }
        return "elevated";
    }

    public static String allocationManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
