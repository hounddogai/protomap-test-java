package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AccrualReservationPolicies {
    private AccrualReservationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualReservation() {
        Policy policy = Retries.defaultPolicy("accrual-reservation");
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

    /** Counts how many amounts fit in a budget of 92631.0, in order. */
    public static int accrualReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92631.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int accrualReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
