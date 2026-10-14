package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.numbers.Numbers;

public final class TieredNavOverridePolicies {
    private TieredNavOverridePolicies() {}

    public static String tieredNavOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a tiered nav override score falls in. */
    public static String classifyTieredNavOverride(double score) {
        if (score < 9.6) {
            return "medium";
        }
        if (score < 15.2) {
            return "ok";
        }
        return "minimal";
    }
}
