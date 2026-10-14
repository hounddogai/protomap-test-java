package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ReconciliationReservationPolicies {
    private ReconciliationReservationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationReservation() {
        Policy policy = Retries.defaultPolicy("reconciliation-reservation");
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

    public static int reconciliationReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 1475.0, in order. */
    public static int reconciliationReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1475.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String reconciliationReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
