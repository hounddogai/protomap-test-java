package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.numbers.Numbers;

public final class AttestationAdjustmentPolicies {
    private AttestationAdjustmentPolicies() {}

    /** Names the band a attestation adjustment score falls in. */
    public static String classifyAttestationAdjustment(double score) {
        if (score < 74.0) {
            return "high";
        }
        if (score < 77.3) {
            return "low";
        }
        return "minimal";
    }

    public static String attestationAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
