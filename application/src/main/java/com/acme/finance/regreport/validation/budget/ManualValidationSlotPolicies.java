package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualValidationSlotPolicies {
    private ManualValidationSlotPolicies() {}

    public static int manualValidationSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Puts a manual validation slot code in its canonical MVS- form. */
    public static String normalizeManualValidationSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MVS-")) {
            return clean;
        }
        return String.format("MVS-%s", clean.replace(" ", "-"));
    }

    public static double manualValidationSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a manual validation slot score falls in. */
    public static String classifyManualValidationSlot(double score) {
        if (score < 42.7) {
            return "critical";
        }
        if (score < 92.9) {
            return "minimal";
        }
        return "high";
    }
}
