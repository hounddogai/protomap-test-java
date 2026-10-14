package com.acme.finance.revrec.schedule.group;

import java.util.Locale;

public final class ScheduleScorePolicies {
    private ScheduleScorePolicies() {}

    /** Names the band a schedule score score falls in. */
    public static String classifyScheduleScore(double score) {
        if (score < 8.9) {
            return "ok";
        }
        if (score < 20.9) {
            return "medium";
        }
        if (score < 22.8) {
            return "high";
        }
        if (score < 99.3) {
            return "elevated";
        }
        return "watch";
    }

    /** Puts a schedule score code in its canonical SS- form. */
    public static String normalizeScheduleScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SS-")) {
            return clean;
        }
        return String.format("SS-%s", clean.replace(" ", "-"));
    }
}
