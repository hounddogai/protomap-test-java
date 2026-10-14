package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualNexusSchedulePolicies {
    private ManualNexusSchedulePolicies() {}

    /** Puts a manual nexus schedule code in its canonical MNS- form. */
    public static String normalizeManualNexusScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MNS-")) {
            return clean;
        }
        return String.format("MNS-%s", clean.replace(" ", "-"));
    }

    public static String manualNexusScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a manual nexus schedule score falls in. */
    public static String classifyManualNexusSchedule(double score) {
        if (score < 40.2) {
            return "critical";
        }
        if (score < 97.2) {
            return "ok";
        }
        if (score < 98.7) {
            return "medium";
        }
        return "high";
    }

    public static double manualNexusScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
