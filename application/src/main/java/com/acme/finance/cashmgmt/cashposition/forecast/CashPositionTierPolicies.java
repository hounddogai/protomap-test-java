package com.acme.finance.cashmgmt.cashposition.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CashPositionTierPolicies {
    private CashPositionTierPolicies() {}

    public static double cashPositionTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String cashPositionTierBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a cash position tier code in its canonical CPT- form. */
    public static String normalizeCashPositionTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPT-")) {
            return clean;
        }
        return String.format("CPT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a cash position tier score falls in. */
    public static String classifyCashPositionTier(double score) {
        if (score < 4.5) {
            return "medium";
        }
        if (score < 43.9) {
            return "minimal";
        }
        if (score < 55.4) {
            return "critical";
        }
        return "watch";
    }
}
