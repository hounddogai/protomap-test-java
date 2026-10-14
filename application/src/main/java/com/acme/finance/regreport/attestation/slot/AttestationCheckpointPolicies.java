package com.acme.finance.regreport.attestation.slot;

import java.util.List;
import java.util.Locale;

public final class AttestationCheckpointPolicies {
    private AttestationCheckpointPolicies() {}

    /** Names the band a attestation checkpoint score falls in. */
    public static String classifyAttestationCheckpoint(double score) {
        if (score < 13.5) {
            return "low";
        }
        if (score < 16.8) {
            return "elevated";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 54993.0, in order. */
    public static int attestationCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54993.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a attestation checkpoint code in its canonical AC- form. */
    public static String normalizeAttestationCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AC-")) {
            return clean;
        }
        return String.format("AC-%s", clean.replace(" ", "-"));
    }
}
