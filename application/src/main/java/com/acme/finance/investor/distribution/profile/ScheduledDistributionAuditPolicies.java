package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ScheduledDistributionAuditPolicies {
    private ScheduledDistributionAuditPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledDistributionAudit() {
        Policy policy = Retries.defaultPolicy("scheduled-distribution-audit");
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

    public static String scheduledDistributionAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 48534.0, in order. */
    public static int scheduledDistributionAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48534.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
