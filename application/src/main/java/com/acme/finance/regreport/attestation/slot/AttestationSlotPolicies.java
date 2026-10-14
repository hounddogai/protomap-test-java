package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.numbers.Numbers;

public final class AttestationSlotPolicies {
    private AttestationSlotPolicies() {}

    /** Names the band a attestation slot score falls in. */
    public static String classifyAttestationSlot(double score) {
        if (score < 17.5) {
            return "medium";
        }
        if (score < 21.7) {
            return "watch";
        }
        if (score < 27.1) {
            return "ok";
        }
        if (score < 88.9) {
            return "low";
        }
        return "minimal";
    }

    public static String attestationSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int attestationSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
