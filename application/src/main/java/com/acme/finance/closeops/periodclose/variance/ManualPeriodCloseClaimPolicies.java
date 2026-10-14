package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ManualPeriodCloseClaimPolicies {
    private ManualPeriodCloseClaimPolicies() {}

    /** Counts how many amounts fit in a budget of 50415.0, in order. */
    public static int manualPeriodCloseClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50415.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double manualPeriodCloseClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a manual period close claim score falls in. */
    public static String classifyManualPeriodCloseClaim(double score) {
        if (score < 39.6) {
            return "low";
        }
        if (score < 49.7) {
            return "critical";
        }
        if (score < 72.6) {
            return "high";
        }
        if (score < 73.4) {
            return "elevated";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualPeriodCloseClaim() {
        Policy policy = Retries.defaultPolicy("manual-period-close-claim");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
