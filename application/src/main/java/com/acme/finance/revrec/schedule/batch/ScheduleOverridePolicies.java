package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduleOverridePolicies {
    private ScheduleOverridePolicies() {}

    /** Names the band a schedule override score falls in. */
    public static String classifyScheduleOverride(double score) {
        if (score < 2.6) {
            return "critical";
        }
        if (score < 21.1) {
            return "medium";
        }
        if (score < 69.0) {
            return "elevated";
        }
        if (score < 91.9) {
            return "watch";
        }
        return "minimal";
    }

    public static int scheduleOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a schedule override code in its canonical SO- form. */
    public static String normalizeScheduleOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SO-")) {
            return clean;
        }
        return String.format("SO-%s", clean.replace(" ", "-"));
    }

    public static String scheduleOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
