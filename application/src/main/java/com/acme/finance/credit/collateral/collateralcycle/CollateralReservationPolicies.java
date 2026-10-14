package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CollateralReservationPolicies {
    private CollateralReservationPolicies() {}

    public static int collateralReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static double collateralReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a collateral reservation code in its canonical CR- form. */
    public static String normalizeCollateralReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CR-")) {
            return clean;
        }
        return String.format("CR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a collateral reservation score falls in. */
    public static String classifyCollateralReservation(double score) {
        if (score < 9.8) {
            return "elevated";
        }
        if (score < 14.6) {
            return "critical";
        }
        if (score < 54.8) {
            return "watch";
        }
        return "low";
    }
}
