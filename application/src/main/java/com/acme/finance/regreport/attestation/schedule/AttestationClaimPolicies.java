package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AttestationClaimPolicies {
    private AttestationClaimPolicies() {}

    /** Counts how many amounts fit in a budget of 13466.0, in order. */
    public static int attestationClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13466.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a attestation claim score falls in. */
    public static String classifyAttestationClaim(double score) {
        if (score < 24.1) {
            return "medium";
        }
        if (score < 58.9) {
            return "low";
        }
        if (score < 60.3) {
            return "critical";
        }
        if (score < 88.7) {
            return "minimal";
        }
        return "elevated";
    }

    public static String attestationClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
