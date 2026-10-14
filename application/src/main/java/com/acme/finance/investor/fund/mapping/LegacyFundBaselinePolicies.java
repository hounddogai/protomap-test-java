package com.acme.finance.investor.fund.mapping;

public final class LegacyFundBaselinePolicies {
    private LegacyFundBaselinePolicies() {}

    public static int legacyFundBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a legacy fund baseline score falls in. */
    public static String classifyLegacyFundBaseline(double score) {
        if (score < 86.1) {
            return "high";
        }
        if (score < 98.6) {
            return "ok";
        }
        return "minimal";
    }
}
