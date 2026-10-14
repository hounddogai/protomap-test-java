package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class NavMappingPolicies {
    private NavMappingPolicies() {}

    public static String navMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a nav mapping score falls in. */
    public static String classifyNavMapping(double score) {
        if (score < 14.3) {
            return "critical";
        }
        if (score < 21.4) {
            return "low";
        }
        return "high";
    }

    public static double navMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a nav mapping code in its canonical NM- form. */
    public static String normalizeNavMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NM-")) {
            return clean;
        }
        return String.format("NM-%s", clean.replace(" ", "-"));
    }
}
