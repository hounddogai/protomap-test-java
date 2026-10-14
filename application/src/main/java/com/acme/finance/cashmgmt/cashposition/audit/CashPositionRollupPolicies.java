package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CashPositionRollupPolicies {
    private CashPositionRollupPolicies() {}

    /** Puts a cash position rollup code in its canonical CPR- form. */
    public static String normalizeCashPositionRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPR-")) {
            return clean;
        }
        return String.format("CPR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a cash position rollup score falls in. */
    public static String classifyCashPositionRollup(double score) {
        if (score < 38.4) {
            return "elevated";
        }
        if (score < 59.9) {
            return "critical";
        }
        if (score < 71.8) {
            return "ok";
        }
        if (score < 87.8) {
            return "low";
        }
        return "medium";
    }

    public static double cashPositionRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
