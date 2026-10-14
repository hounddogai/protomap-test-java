package com.acme.finance.credit.creditline.linemilestone;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimaryCreditLineProfilePolicies {
    private PrimaryCreditLineProfilePolicies() {}

    /** Names the band a primary credit line profile score falls in. */
    public static String classifyPrimaryCreditLineProfile(double score) {
        if (score < 15.5) {
            return "watch";
        }
        if (score < 43.2) {
            return "medium";
        }
        return "minimal";
    }

    public static String primaryCreditLineProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
