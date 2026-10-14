package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.numbers.Numbers;

public final class StandalonePriceAuditPolicies {
    private StandalonePriceAuditPolicies() {}

    public static double standalonePriceAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int standalonePriceAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a standalone price audit score falls in. */
    public static String classifyStandalonePriceAudit(double score) {
        if (score < 42.6) {
            return "elevated";
        }
        if (score < 58.9) {
            return "critical";
        }
        if (score < 91.9) {
            return "watch";
        }
        if (score < 96.4) {
            return "high";
        }
        return "minimal";
    }
}
