package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class LenientAmortizationClaimPolicies {
    private LenientAmortizationClaimPolicies() {}

    /** Names the band a lenient amortization claim score falls in. */
    public static String classifyLenientAmortizationClaim(double score) {
        if (score < 45.1) {
            return "elevated";
        }
        if (score < 60.0) {
            return "low";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 59340.0, in order. */
    public static int lenientAmortizationClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59340.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientAmortizationClaim() {
        Policy policy = Retries.defaultPolicy("lenient-amortization-claim");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
