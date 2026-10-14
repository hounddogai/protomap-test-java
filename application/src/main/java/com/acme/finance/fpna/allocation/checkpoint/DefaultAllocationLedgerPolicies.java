package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultAllocationLedgerPolicies {
    private DefaultAllocationLedgerPolicies() {}

    public static double defaultAllocationLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a default allocation ledger score falls in. */
    public static String classifyDefaultAllocationLedger(double score) {
        if (score < 35.5) {
            return "elevated";
        }
        if (score < 46.9) {
            return "minimal";
        }
        if (score < 50.0) {
            return "low";
        }
        if (score < 84.6) {
            return "medium";
        }
        return "high";
    }
}
