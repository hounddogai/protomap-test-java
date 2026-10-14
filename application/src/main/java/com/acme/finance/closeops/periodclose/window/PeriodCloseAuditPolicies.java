package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.numbers.Numbers;

public final class PeriodCloseAuditPolicies {
    private PeriodCloseAuditPolicies() {}

    public static double periodCloseAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.64;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a period close audit score falls in. */
    public static String classifyPeriodCloseAudit(double score) {
        if (score < 34.8) {
            return "minimal";
        }
        if (score < 53.8) {
            return "watch";
        }
        if (score < 70.4) {
            return "elevated";
        }
        if (score < 73.4) {
            return "ok";
        }
        return "low";
    }
}
