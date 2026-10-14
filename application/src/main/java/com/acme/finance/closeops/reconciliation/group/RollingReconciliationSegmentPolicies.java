package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RollingReconciliationSegmentPolicies {
    private RollingReconciliationSegmentPolicies() {}

    public static double rollingReconciliationSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.0;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a rolling reconciliation segment code in its canonical RRS- form. */
    public static String normalizeRollingReconciliationSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RRS-")) {
            return clean;
        }
        return String.format("RRS-%s", clean.replace(" ", "-"));
    }

    public static String rollingReconciliationSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a rolling reconciliation segment score falls in. */
    public static String classifyRollingReconciliationSegment(double score) {
        if (score < 35.3) {
            return "elevated";
        }
        if (score < 40.3) {
            return "low";
        }
        if (score < 79.1) {
            return "minimal";
        }
        return "medium";
    }
}
