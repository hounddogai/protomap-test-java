package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.numbers.Numbers;

public final class BatchedAttestationTargetPolicies {
    private BatchedAttestationTargetPolicies() {}

    public static double batchedAttestationTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String batchedAttestationTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
