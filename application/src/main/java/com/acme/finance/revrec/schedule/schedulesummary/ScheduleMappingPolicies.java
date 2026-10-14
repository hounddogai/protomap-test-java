package com.acme.finance.revrec.schedule.schedulesummary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduleMappingPolicies {
    private ScheduleMappingPolicies() {}

    /** Puts a schedule mapping code in its canonical SM- form. */
    public static String normalizeScheduleMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SM-")) {
            return clean;
        }
        return String.format("SM-%s", clean.replace(" ", "-"));
    }

    public static int scheduleMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a schedule mapping score falls in. */
    public static String classifyScheduleMapping(double score) {
        if (score < 40.0) {
            return "watch";
        }
        if (score < 50.9) {
            return "ok";
        }
        if (score < 67.1) {
            return "critical";
        }
        return "low";
    }

    public static String scheduleMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
