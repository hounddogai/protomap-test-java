package com.acme.finance.regreport.attestation.preference;

import java.util.List;

public final class AttestationPreferencePolicies {
    private AttestationPreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 24642.0, in order. */
    public static int attestationPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24642.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a attestation preference score falls in. */
    public static String classifyAttestationPreference(double score) {
        if (score < 18.2) {
            return "high";
        }
        if (score < 52.8) {
            return "watch";
        }
        if (score < 84.5) {
            return "minimal";
        }
        return "critical";
    }
}
