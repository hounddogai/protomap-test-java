package com.acme.finance.regreport.statutoryreturn.assignment;

public final class SeasonalStatutoryReturnLedgerPolicies {
    private SeasonalStatutoryReturnLedgerPolicies() {}

    public static int seasonalStatutoryReturnLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a seasonal statutory return ledger score falls in. */
    public static String classifySeasonalStatutoryReturnLedger(double score) {
        if (score < 35.0) {
            return "elevated";
        }
        if (score < 41.4) {
            return "critical";
        }
        if (score < 53.5) {
            return "medium";
        }
        return "low";
    }
}
