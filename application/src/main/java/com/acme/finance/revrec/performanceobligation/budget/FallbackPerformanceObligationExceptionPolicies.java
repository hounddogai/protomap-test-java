package com.acme.finance.revrec.performanceobligation.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FallbackPerformanceObligationExceptionPolicies {
    private FallbackPerformanceObligationExceptionPolicies() {}

    public static double fallbackPerformanceObligationExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a fallback performance obligation exception code in its canonical FPOE- form. */
    public static String normalizeFallbackPerformanceObligationExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FPOE-")) {
            return clean;
        }
        return String.format("FPOE-%s", clean.replace(" ", "-"));
    }
}
