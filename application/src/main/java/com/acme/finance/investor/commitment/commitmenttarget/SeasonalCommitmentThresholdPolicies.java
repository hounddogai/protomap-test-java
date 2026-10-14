package com.acme.finance.investor.commitment.commitmenttarget;

import java.util.Locale;

public final class SeasonalCommitmentThresholdPolicies {
    private SeasonalCommitmentThresholdPolicies() {}

    public static int seasonalCommitmentThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a seasonal commitment threshold code in its canonical SCT- form. */
    public static String normalizeSeasonalCommitmentThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCT-")) {
            return clean;
        }
        return String.format("SCT-%s", clean.replace(" ", "-"));
    }
}
