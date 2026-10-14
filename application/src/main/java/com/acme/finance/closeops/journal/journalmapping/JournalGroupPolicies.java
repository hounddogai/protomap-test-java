package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class JournalGroupPolicies {
    private JournalGroupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeJournalGroup() {
        Policy policy = Retries.defaultPolicy("journal-group");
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

    /** Counts how many amounts fit in a budget of 47115.0, in order. */
    public static int journalGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 47115.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
