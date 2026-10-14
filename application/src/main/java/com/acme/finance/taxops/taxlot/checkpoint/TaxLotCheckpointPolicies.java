package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TaxLotCheckpointPolicies {
    private TaxLotCheckpointPolicies() {}

    /** Counts how many amounts fit in a budget of 88352.0, in order. */
    public static int taxLotCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 88352.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotCheckpoint() {
        Policy policy = Retries.defaultPolicy("tax-lot-checkpoint");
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
}
