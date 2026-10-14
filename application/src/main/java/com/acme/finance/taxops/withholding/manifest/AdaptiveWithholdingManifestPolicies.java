package com.acme.finance.taxops.withholding.manifest;

import java.util.Locale;

public final class AdaptiveWithholdingManifestPolicies {
    private AdaptiveWithholdingManifestPolicies() {}

    /** Puts a adaptive withholding manifest code in its canonical AWM- form. */
    public static String normalizeAdaptiveWithholdingManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AWM-")) {
            return clean;
        }
        return String.format("AWM-%s", clean.replace(" ", "-"));
    }

    public static int adaptiveWithholdingManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
