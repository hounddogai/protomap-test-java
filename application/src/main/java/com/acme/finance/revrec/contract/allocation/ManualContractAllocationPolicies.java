package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.numbers.Numbers;

public final class ManualContractAllocationPolicies {
    private ManualContractAllocationPolicies() {}

    /** Names the band a manual contract allocation score falls in. */
    public static String classifyManualContractAllocation(double score) {
        if (score < 29.5) {
            return "high";
        }
        if (score < 41.9) {
            return "medium";
        }
        if (score < 65.9) {
            return "elevated";
        }
        if (score < 85.5) {
            return "ok";
        }
        return "watch";
    }

    public static String manualContractAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double manualContractAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.86;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
