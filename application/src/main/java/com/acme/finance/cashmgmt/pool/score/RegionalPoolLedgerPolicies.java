package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.numbers.Numbers;

public final class RegionalPoolLedgerPolicies {
    private RegionalPoolLedgerPolicies() {}

    /** Names the band a regional pool ledger score falls in. */
    public static String classifyRegionalPoolLedger(double score) {
        if (score < 22.3) {
            return "watch";
        }
        if (score < 23.3) {
            return "minimal";
        }
        if (score < 31.4) {
            return "critical";
        }
        return "elevated";
    }

    public static String regionalPoolLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
