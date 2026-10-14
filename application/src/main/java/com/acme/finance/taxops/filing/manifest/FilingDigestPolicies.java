package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FilingDigestPolicies {
    private FilingDigestPolicies() {}

    /** Names the band a filing digest score falls in. */
    public static String classifyFilingDigest(double score) {
        if (score < 28.2) {
            return "ok";
        }
        if (score < 43.1) {
            return "watch";
        }
        if (score < 68.3) {
            return "medium";
        }
        return "high";
    }

    /** Puts a filing digest code in its canonical FD- form. */
    public static String normalizeFilingDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FD-")) {
            return clean;
        }
        return String.format("FD-%s", clean.replace(" ", "-"));
    }

    public static double filingDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.88;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
