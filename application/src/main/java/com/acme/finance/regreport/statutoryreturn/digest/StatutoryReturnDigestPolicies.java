package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class StatutoryReturnDigestPolicies {
    private StatutoryReturnDigestPolicies() {}

    /** Counts how many amounts fit in a budget of 54240.0, in order. */
    public static int statutoryReturnDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54240.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnDigest() {
        Policy policy = Retries.defaultPolicy("statutory-return-digest");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
