package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.Locale;

public final class StatutoryReturnMilestonePolicies {
    private StatutoryReturnMilestonePolicies() {}

    /** Names the band a statutory return milestone score falls in. */
    public static String classifyStatutoryReturnMilestone(double score) {
        if (score < 69.4) {
            return "ok";
        }
        if (score < 70.5) {
            return "elevated";
        }
        return "minimal";
    }

    /** Puts a statutory return milestone code in its canonical SRM- form. */
    public static String normalizeStatutoryReturnMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRM-")) {
            return clean;
        }
        return String.format("SRM-%s", clean.replace(" ", "-"));
    }

    public static int statutoryReturnMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
