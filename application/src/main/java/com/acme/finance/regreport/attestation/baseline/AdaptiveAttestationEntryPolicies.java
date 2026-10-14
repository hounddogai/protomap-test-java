package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.numbers.Numbers;

public final class AdaptiveAttestationEntryPolicies {
    private AdaptiveAttestationEntryPolicies() {}

    public static int adaptiveAttestationEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static double adaptiveAttestationEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
