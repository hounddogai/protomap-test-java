package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.numbers.Numbers;

public final class RollingJournalClaimPolicies {
    private RollingJournalClaimPolicies() {}

    public static int rollingJournalClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String rollingJournalClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
