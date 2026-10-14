package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ValidationExceptionPolicies {
    private ValidationExceptionPolicies() {}

    /** Puts a validation exception code in its canonical VE- form. */
    public static String normalizeValidationExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VE-")) {
            return clean;
        }
        return String.format("VE-%s", clean.replace(" ", "-"));
    }

    public static double validationExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int validationExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
