package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.numbers.Numbers;

public final class AttestationRecordPolicies {
    private AttestationRecordPolicies() {}

    public static double attestationRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a attestation record score falls in. */
    public static String classifyAttestationRecord(double score) {
        if (score < 42.6) {
            return "elevated";
        }
        if (score < 74.3) {
            return "minimal";
        }
        return "watch";
    }

    public static int attestationRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
