package com.acme.finance.regreport.validation.validationrequest;

import java.util.Locale;

public final class GlobalValidationRequestPolicies {
    private GlobalValidationRequestPolicies() {}

    /** Puts a global validation request code in its canonical GVR- form. */
    public static String normalizeGlobalValidationRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GVR-")) {
            return clean;
        }
        return String.format("GVR-%s", clean.replace(" ", "-"));
    }

    public static int globalValidationRequestSpan(int start, int end) {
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
