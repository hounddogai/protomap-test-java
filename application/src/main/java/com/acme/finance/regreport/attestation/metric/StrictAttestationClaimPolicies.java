package com.acme.finance.regreport.attestation.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StrictAttestationClaimPolicies {
    private StrictAttestationClaimPolicies() {}

    public static double strictAttestationClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 51235.0, in order. */
    public static int strictAttestationClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51235.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
