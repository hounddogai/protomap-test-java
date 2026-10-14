package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduleClaimPolicies {
    private ScheduleClaimPolicies() {}

    /** Puts a schedule claim code in its canonical SC- form. */
    public static String normalizeScheduleClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SC-")) {
            return clean;
        }
        return String.format("SC-%s", clean.replace(" ", "-"));
    }

    public static int scheduleClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static double scheduleClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.83;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a schedule claim score falls in. */
    public static String classifyScheduleClaim(double score) {
        if (score < 20.2) {
            return "ok";
        }
        if (score < 38.8) {
            return "medium";
        }
        if (score < 66.5) {
            return "watch";
        }
        return "minimal";
    }
}
