package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PrimaryDistributionTargetPolicies {
    private PrimaryDistributionTargetPolicies() {}

    public static double primaryDistributionTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a primary distribution target score falls in. */
    public static String classifyPrimaryDistributionTarget(double score) {
        if (score < 16.6) {
            return "ok";
        }
        if (score < 74.1) {
            return "minimal";
        }
        return "high";
    }

    public static int primaryDistributionTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a primary distribution target code in its canonical PDT- form. */
    public static String normalizePrimaryDistributionTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PDT-")) {
            return clean;
        }
        return String.format("PDT-%s", clean.replace(" ", "-"));
    }
}
