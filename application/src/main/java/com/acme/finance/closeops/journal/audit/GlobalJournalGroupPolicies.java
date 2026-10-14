package com.acme.finance.closeops.journal.audit;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class GlobalJournalGroupPolicies {
    private GlobalJournalGroupPolicies() {}

    public static String globalJournalGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalJournalGroup() {
        Policy policy = Retries.defaultPolicy("global-journal-group");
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

    /** Counts how many amounts fit in a budget of 84765.0, in order. */
    public static int globalJournalGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84765.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
