package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PendingJournalAuditPolicies {
    private PendingJournalAuditPolicies() {}

    /** Counts how many amounts fit in a budget of 14085.0, in order. */
    public static int pendingJournalAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14085.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a pending journal audit score falls in. */
    public static String classifyPendingJournalAudit(double score) {
        if (score < 23.3) {
            return "high";
        }
        if (score < 31.8) {
            return "low";
        }
        return "medium";
    }

    public static String pendingJournalAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int pendingJournalAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
