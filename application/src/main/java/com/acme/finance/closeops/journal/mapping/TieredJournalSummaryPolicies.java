package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.numbers.Numbers;

public final class TieredJournalSummaryPolicies {
    private TieredJournalSummaryPolicies() {}

    public static int tieredJournalSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static double tieredJournalSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
