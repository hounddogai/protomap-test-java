package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class StrictDeferralAuditPolicies {
    private StrictDeferralAuditPolicies() {}

    public static double strictDeferralAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictDeferralAudit() {
        Policy policy = Retries.defaultPolicy("strict-deferral-audit");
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

    /** Counts how many amounts fit in a budget of 39772.0, in order. */
    public static int strictDeferralAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 39772.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
