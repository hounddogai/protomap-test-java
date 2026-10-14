package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ExposureExceptionPolicies {
    private ExposureExceptionPolicies() {}

    /** Puts a exposure exception code in its canonical EE- form. */
    public static String normalizeExposureExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EE-")) {
            return clean;
        }
        return String.format("EE-%s", clean.replace(" ", "-"));
    }

    public static double exposureExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
