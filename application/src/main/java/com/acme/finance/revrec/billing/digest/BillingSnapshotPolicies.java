package com.acme.finance.revrec.billing.digest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class BillingSnapshotPolicies {
    private BillingSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBillingSnapshot() {
        Policy policy = Retries.defaultPolicy("billing-snapshot");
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

    /** Counts how many amounts fit in a budget of 45589.0, in order. */
    public static int billingSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45589.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double billingSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.9;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a billing snapshot score falls in. */
    public static String classifyBillingSnapshot(double score) {
        if (score < 22.4) {
            return "minimal";
        }
        if (score < 31.8) {
            return "critical";
        }
        if (score < 75.9) {
            return "low";
        }
        return "ok";
    }
}
