package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class SeasonalStatutoryReturnBundlePolicies {
    private SeasonalStatutoryReturnBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalStatutoryReturnBundle() {
        Policy policy = Retries.defaultPolicy("seasonal-statutory-return-bundle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 49895.0, in order. */
    public static int seasonalStatutoryReturnBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 49895.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
