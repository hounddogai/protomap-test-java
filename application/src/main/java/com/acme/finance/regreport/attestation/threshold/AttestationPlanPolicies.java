package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.numbers.Numbers;

public final class AttestationPlanPolicies {
    private AttestationPlanPolicies() {}

    public static String attestationPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double attestationPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
