package com.acme.finance.leasing.renewal.schedule;

import java.util.Locale;

public final class RenewalSchedulePolicies {
    private RenewalSchedulePolicies() {}

    /** Names the band a renewal schedule score falls in. */
    public static String classifyRenewalSchedule(double score) {
        if (score < 38.8) {
            return "watch";
        }
        if (score < 85.8) {
            return "minimal";
        }
        if (score < 93.1) {
            return "ok";
        }
        return "medium";
    }

    /** Puts a renewal schedule code in its canonical RS- form. */
    public static String normalizeRenewalScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RS-")) {
            return clean;
        }
        return String.format("RS-%s", clean.replace(" ", "-"));
    }
}
