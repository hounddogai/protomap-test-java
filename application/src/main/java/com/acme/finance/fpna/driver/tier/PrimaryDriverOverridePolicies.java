package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimaryDriverOverridePolicies {
    private PrimaryDriverOverridePolicies() {}

    /** Names the band a primary driver override score falls in. */
    public static String classifyPrimaryDriverOverride(double score) {
        if (score < 4.2) {
            return "watch";
        }
        if (score < 83.8) {
            return "minimal";
        }
        return "ok";
    }

    public static int primaryDriverOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static String primaryDriverOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
