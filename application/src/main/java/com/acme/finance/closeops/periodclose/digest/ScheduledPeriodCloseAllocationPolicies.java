package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledPeriodCloseAllocationPolicies {
    private ScheduledPeriodCloseAllocationPolicies() {}

    /** Puts a scheduled period close allocation code in its canonical SPCA- form. */
    public static String normalizeScheduledPeriodCloseAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPCA-")) {
            return clean;
        }
        return String.format("SPCA-%s", clean.replace(" ", "-"));
    }

    public static double scheduledPeriodCloseAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.8;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a scheduled period close allocation score falls in. */
    public static String classifyScheduledPeriodCloseAllocation(double score) {
        if (score < 56.0) {
            return "elevated";
        }
        if (score < 59.4) {
            return "ok";
        }
        return "medium";
    }
}
