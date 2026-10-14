package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AllocationReservationPolicies {
    private AllocationReservationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationReservation() {
        Policy policy = Retries.defaultPolicy("allocation-reservation");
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

    public static String allocationReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 32546.0, in order. */
    public static int allocationReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 32546.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a allocation reservation score falls in. */
    public static String classifyAllocationReservation(double score) {
        if (score < 21.8) {
            return "minimal";
        }
        if (score < 53.5) {
            return "watch";
        }
        if (score < 66.9) {
            return "ok";
        }
        if (score < 69.5) {
            return "critical";
        }
        return "high";
    }
}
