package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AllocationSchedulePolicies {
    private AllocationSchedulePolicies() {}

    /** Names the band a allocation schedule score falls in. */
    public static String classifyAllocationSchedule(double score) {
        if (score < 44.5) {
            return "critical";
        }
        if (score < 64.2) {
            return "medium";
        }
        if (score < 70.6) {
            return "ok";
        }
        return "watch";
    }

    public static double allocationScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.17;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a allocation schedule code in its canonical AS- form. */
    public static String normalizeAllocationScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AS-")) {
            return clean;
        }
        return String.format("AS-%s", clean.replace(" ", "-"));
    }
}
