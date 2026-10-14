package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ScheduledNexusLedgerPolicies {
    private ScheduledNexusLedgerPolicies() {}

    public static double scheduledNexusLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledNexusLedger() {
        Policy policy = Retries.defaultPolicy("scheduled-nexus-ledger");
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

    /** Counts how many amounts fit in a budget of 66196.0, in order. */
    public static int scheduledNexusLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66196.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
