package com.acme.finance.regreport.attestation.ledger;

import java.util.List;

public final class DefaultAttestationRulePolicies {
    private DefaultAttestationRulePolicies() {}

    /** Names the band a default attestation rule score falls in. */
    public static String classifyDefaultAttestationRule(double score) {
        if (score < 22.3) {
            return "elevated";
        }
        if (score < 34.5) {
            return "watch";
        }
        if (score < 37.7) {
            return "ok";
        }
        if (score < 97.2) {
            return "critical";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 939.0, in order. */
    public static int defaultAttestationRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 939.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
