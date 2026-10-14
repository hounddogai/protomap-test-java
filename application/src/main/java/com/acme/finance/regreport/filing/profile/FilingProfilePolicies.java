package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.numbers.Numbers;

public final class FilingProfilePolicies {
    private FilingProfilePolicies() {}

    /** Names the band a filing profile score falls in. */
    public static String classifyFilingProfile(double score) {
        if (score < 20.2) {
            return "ok";
        }
        if (score < 33.8) {
            return "medium";
        }
        if (score < 78.6) {
            return "watch";
        }
        return "critical";
    }

    public static String filingProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
