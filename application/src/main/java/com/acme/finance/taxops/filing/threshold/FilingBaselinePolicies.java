package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.numbers.Numbers;

public final class FilingBaselinePolicies {
    private FilingBaselinePolicies() {}

    /** Names the band a filing baseline score falls in. */
    public static String classifyFilingBaseline(double score) {
        if (score < 11.7) {
            return "minimal";
        }
        if (score < 20.8) {
            return "watch";
        }
        if (score < 54.4) {
            return "elevated";
        }
        if (score < 95.8) {
            return "ok";
        }
        return "low";
    }

    public static String filingBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
