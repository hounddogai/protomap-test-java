package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ScheduledConsolidationQuotaPolicies {
    private ScheduledConsolidationQuotaPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledConsolidationQuota() {
        Policy policy = Retries.defaultPolicy("scheduled-consolidation-quota");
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

    /** Names the band a scheduled consolidation quota score falls in. */
    public static String classifyScheduledConsolidationQuota(double score) {
        if (score < 44.4) {
            return "medium";
        }
        if (score < 68.5) {
            return "critical";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 85425.0, in order. */
    public static int scheduledConsolidationQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85425.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double scheduledConsolidationQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
