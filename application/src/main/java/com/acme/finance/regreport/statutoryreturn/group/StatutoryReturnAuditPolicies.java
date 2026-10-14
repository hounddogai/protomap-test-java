package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class StatutoryReturnAuditPolicies {
    private StatutoryReturnAuditPolicies() {}

    public static double statutoryReturnAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnAudit() {
        Policy policy = Retries.defaultPolicy("statutory-return-audit");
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

    /** Counts how many amounts fit in a budget of 65990.0, in order. */
    public static int statutoryReturnAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 65990.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
