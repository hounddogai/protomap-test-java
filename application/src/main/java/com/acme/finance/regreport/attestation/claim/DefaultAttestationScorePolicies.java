package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultAttestationScorePolicies {
    private DefaultAttestationScorePolicies() {}

    public static double defaultAttestationScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int defaultAttestationScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static String defaultAttestationScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
