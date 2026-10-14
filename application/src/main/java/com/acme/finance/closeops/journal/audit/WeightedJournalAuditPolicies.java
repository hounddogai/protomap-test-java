package com.acme.finance.closeops.journal.audit;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class WeightedJournalAuditPolicies {
    private WeightedJournalAuditPolicies() {}

    public static int weightedJournalAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedJournalAudit() {
        Policy policy = Retries.defaultPolicy("weighted-journal-audit");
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

    /** Counts how many amounts fit in a budget of 91267.0, in order. */
    public static int weightedJournalAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91267.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a weighted journal audit score falls in. */
    public static String classifyWeightedJournalAudit(double score) {
        if (score < 64.8) {
            return "low";
        }
        if (score < 92.6) {
            return "elevated";
        }
        if (score < 96.7) {
            return "watch";
        }
        return "medium";
    }
}
