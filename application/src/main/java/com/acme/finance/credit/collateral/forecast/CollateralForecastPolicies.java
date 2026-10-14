package com.acme.finance.credit.collateral.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CollateralForecastPolicies {
    private CollateralForecastPolicies() {}

    public static double collateralForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String collateralForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a collateral forecast code in its canonical CF- form. */
    public static String normalizeCollateralForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CF-")) {
            return clean;
        }
        return String.format("CF-%s", clean.replace(" ", "-"));
    }

    public static int collateralForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
