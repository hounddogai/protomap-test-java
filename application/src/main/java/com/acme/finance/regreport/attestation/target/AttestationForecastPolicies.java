package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.numbers.Numbers;

public final class AttestationForecastPolicies {
    private AttestationForecastPolicies() {}

    /** Names the band a attestation forecast score falls in. */
    public static String classifyAttestationForecast(double score) {
        if (score < 2.6) {
            return "watch";
        }
        if (score < 67.4) {
            return "high";
        }
        return "minimal";
    }

    public static double attestationForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int attestationForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
