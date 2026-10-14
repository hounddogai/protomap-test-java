package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.numbers.Numbers;

public final class StatutoryReturnAgreementPolicies {
    private StatutoryReturnAgreementPolicies() {}

    public static String statutoryReturnAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int statutoryReturnAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a statutory return agreement score falls in. */
    public static String classifyStatutoryReturnAgreement(double score) {
        if (score < 22.7) {
            return "ok";
        }
        if (score < 41.0) {
            return "elevated";
        }
        if (score < 60.7) {
            return "high";
        }
        return "critical";
    }
}
