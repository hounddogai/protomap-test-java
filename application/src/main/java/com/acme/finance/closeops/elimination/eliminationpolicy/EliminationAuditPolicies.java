package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class EliminationAuditPolicies {
    private EliminationAuditPolicies() {}

    /** Puts a elimination audit code in its canonical EA- form. */
    public static String normalizeEliminationAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EA-")) {
            return clean;
        }
        return String.format("EA-%s", clean.replace(" ", "-"));
    }

    public static String eliminationAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double eliminationAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a elimination audit score falls in. */
    public static String classifyEliminationAudit(double score) {
        if (score < 3.4) {
            return "critical";
        }
        if (score < 71.8) {
            return "low";
        }
        if (score < 80.4) {
            return "ok";
        }
        return "elevated";
    }
}
