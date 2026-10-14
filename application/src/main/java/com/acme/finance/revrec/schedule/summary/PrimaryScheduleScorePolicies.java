package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PrimaryScheduleScorePolicies {
    private PrimaryScheduleScorePolicies() {}

    public static double primaryScheduleScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a primary schedule score score falls in. */
    public static String classifyPrimaryScheduleScore(double score) {
        if (score < 13.5) {
            return "high";
        }
        if (score < 18.6) {
            return "ok";
        }
        if (score < 63.8) {
            return "medium";
        }
        if (score < 90.6) {
            return "low";
        }
        return "elevated";
    }

    public static String primaryScheduleScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a primary schedule score code in its canonical PSS- form. */
    public static String normalizePrimaryScheduleScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSS-")) {
            return clean;
        }
        return String.format("PSS-%s", clean.replace(" ", "-"));
    }
}
