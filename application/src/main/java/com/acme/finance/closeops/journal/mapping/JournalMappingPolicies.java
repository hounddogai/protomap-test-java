package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.numbers.Numbers;

public final class JournalMappingPolicies {
    private JournalMappingPolicies() {}

    public static int journalMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static double journalMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
