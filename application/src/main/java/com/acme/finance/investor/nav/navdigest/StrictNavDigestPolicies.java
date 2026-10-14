package com.acme.finance.investor.nav.navdigest;

import com.acme.finance.kit.numbers.Numbers;

public final class StrictNavDigestPolicies {
    private StrictNavDigestPolicies() {}

    public static int strictNavDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String strictNavDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a strict nav digest score falls in. */
    public static String classifyStrictNavDigest(double score) {
        if (score < 10.3) {
            return "critical";
        }
        if (score < 99.3) {
            return "minimal";
        }
        return "ok";
    }
}
