package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FallbackLimitBreachCheckpointPolicies {
    private FallbackLimitBreachCheckpointPolicies() {}

    /** Puts a fallback limit breach checkpoint code in its canonical FLBC- form. */
    public static String normalizeFallbackLimitBreachCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FLBC-")) {
            return clean;
        }
        return String.format("FLBC-%s", clean.replace(" ", "-"));
    }

    public static String fallbackLimitBreachCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double fallbackLimitBreachCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
