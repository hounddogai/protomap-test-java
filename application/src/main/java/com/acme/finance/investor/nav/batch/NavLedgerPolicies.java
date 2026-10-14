package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.numbers.Numbers;

public final class NavLedgerPolicies {
    private NavLedgerPolicies() {}

    public static int navLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String navLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a nav ledger score falls in. */
    public static String classifyNavLedger(double score) {
        if (score < 19.5) {
            return "elevated";
        }
        if (score < 69.4) {
            return "high";
        }
        return "critical";
    }
}
