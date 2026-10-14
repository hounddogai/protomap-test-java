package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RemeasurementLedgerPolicies {
    private RemeasurementLedgerPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRemeasurementLedger() {
        Policy policy = Retries.defaultPolicy("remeasurement-ledger");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 24797.0, in order. */
    public static int remeasurementLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24797.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
