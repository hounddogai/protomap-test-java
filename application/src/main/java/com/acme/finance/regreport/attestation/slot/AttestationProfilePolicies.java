package com.acme.finance.regreport.attestation.slot;

import java.util.List;
import java.util.Locale;

public final class AttestationProfilePolicies {
    private AttestationProfilePolicies() {}

    /** Puts a attestation profile code in its canonical AP- form. */
    public static String normalizeAttestationProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AP-")) {
            return clean;
        }
        return String.format("AP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a attestation profile score falls in. */
    public static String classifyAttestationProfile(double score) {
        if (score < 57.5) {
            return "low";
        }
        if (score < 77.3) {
            return "minimal";
        }
        if (score < 94.9) {
            return "ok";
        }
        if (score < 98.2) {
            return "high";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 21915.0, in order. */
    public static int attestationProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21915.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
