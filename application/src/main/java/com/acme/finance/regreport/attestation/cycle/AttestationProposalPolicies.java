package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AttestationProposalPolicies {
    private AttestationProposalPolicies() {}

    public static String attestationProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 82383.0, in order. */
    public static int attestationProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 82383.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
