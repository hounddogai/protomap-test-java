package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.numbers.Numbers;

public final class CappedJournalAgreementPolicies {
    private CappedJournalAgreementPolicies() {}

    /** Names the band a capped journal agreement score falls in. */
    public static String classifyCappedJournalAgreement(double score) {
        if (score < 16.4) {
            return "elevated";
        }
        if (score < 59.8) {
            return "low";
        }
        if (score < 76.6) {
            return "minimal";
        }
        if (score < 93.4) {
            return "medium";
        }
        return "watch";
    }

    public static double cappedJournalAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int cappedJournalAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static String cappedJournalAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
