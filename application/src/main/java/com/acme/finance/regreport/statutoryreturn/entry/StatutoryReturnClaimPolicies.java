package com.acme.finance.regreport.statutoryreturn.entry;

public final class StatutoryReturnClaimPolicies {
    private StatutoryReturnClaimPolicies() {}

    public static int statutoryReturnClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a statutory return claim score falls in. */
    public static String classifyStatutoryReturnClaim(double score) {
        if (score < 1.5) {
            return "high";
        }
        if (score < 7.7) {
            return "elevated";
        }
        if (score < 27.3) {
            return "ok";
        }
        if (score < 75.2) {
            return "medium";
        }
        return "critical";
    }
}
