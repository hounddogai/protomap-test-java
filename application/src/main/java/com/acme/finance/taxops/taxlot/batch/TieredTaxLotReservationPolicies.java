package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TieredTaxLotReservationPolicies {
    private TieredTaxLotReservationPolicies() {}

    /** Counts how many amounts fit in a budget of 94037.0, in order. */
    public static int tieredTaxLotReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94037.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int tieredTaxLotReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredTaxLotReservation() {
        Policy policy = Retries.defaultPolicy("tiered-tax-lot-reservation");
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

    public static double tieredTaxLotReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.58;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
