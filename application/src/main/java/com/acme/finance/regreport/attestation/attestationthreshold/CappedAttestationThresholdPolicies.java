package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CappedAttestationThresholdPolicies {
    private CappedAttestationThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 49406.0, in order. */
    public static int cappedAttestationThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 49406.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a capped attestation threshold score falls in. */
    public static String classifyCappedAttestationThreshold(double score) {
        if (score < 37.0) {
            return "ok";
        }
        if (score < 37.3) {
            return "critical";
        }
        if (score < 74.9) {
            return "high";
        }
        return "watch";
    }

    public static double cappedAttestationThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.06;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
