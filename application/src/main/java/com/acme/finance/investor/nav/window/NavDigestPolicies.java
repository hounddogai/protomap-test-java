package com.acme.finance.investor.nav.window;

public final class NavDigestPolicies {
    private NavDigestPolicies() {}

    public static int navDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a nav digest score falls in. */
    public static String classifyNavDigest(double score) {
        if (score < 21.6) {
            return "critical";
        }
        if (score < 40.5) {
            return "medium";
        }
        if (score < 56.6) {
            return "minimal";
        }
        if (score < 62.8) {
            return "high";
        }
        return "ok";
    }
}
