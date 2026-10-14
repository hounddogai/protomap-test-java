package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AllocationRecordPolicies {
    private AllocationRecordPolicies() {}

    /** Puts a allocation record code in its canonical AR- form. */
    public static String normalizeAllocationRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AR-")) {
            return clean;
        }
        return String.format("AR-%s", clean.replace(" ", "-"));
    }

    public static double allocationRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.06;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a allocation record score falls in. */
    public static String classifyAllocationRecord(double score) {
        if (score < 8.6) {
            return "watch";
        }
        if (score < 85.1) {
            return "minimal";
        }
        return "critical";
    }
}
