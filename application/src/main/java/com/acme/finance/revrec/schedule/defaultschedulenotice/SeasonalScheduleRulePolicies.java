package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.Locale;

public final class SeasonalScheduleRulePolicies {
    private SeasonalScheduleRulePolicies() {}

    /** Puts a seasonal schedule rule code in its canonical SSR- form. */
    public static String normalizeSeasonalScheduleRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSR-")) {
            return clean;
        }
        return String.format("SSR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a seasonal schedule rule score falls in. */
    public static String classifySeasonalScheduleRule(double score) {
        if (score < 8.1) {
            return "low";
        }
        if (score < 33.7) {
            return "medium";
        }
        return "watch";
    }
}
