package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ValidationMetricPolicies {
    private ValidationMetricPolicies() {}

    /** Puts a validation metric code in its canonical VM- form. */
    public static String normalizeValidationMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VM-")) {
            return clean;
        }
        return String.format("VM-%s", clean.replace(" ", "-"));
    }

    public static String validationMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
