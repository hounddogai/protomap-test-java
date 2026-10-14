package com.acme.finance.investor.allocation.allocationassignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FallbackAllocationAssignmentPolicies {
    private FallbackAllocationAssignmentPolicies() {}

    /** Puts a fallback allocation assignment code in its canonical FAA- form. */
    public static String normalizeFallbackAllocationAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FAA-")) {
            return clean;
        }
        return String.format("FAA-%s", clean.replace(" ", "-"));
    }

    public static String fallbackAllocationAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a fallback allocation assignment score falls in. */
    public static String classifyFallbackAllocationAssignment(double score) {
        if (score < 17.9) {
            return "low";
        }
        if (score < 28.4) {
            return "high";
        }
        if (score < 85.0) {
            return "minimal";
        }
        return "ok";
    }
}
