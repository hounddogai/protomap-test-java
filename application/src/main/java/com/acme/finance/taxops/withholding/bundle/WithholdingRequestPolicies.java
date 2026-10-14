package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WithholdingRequestPolicies {
    private WithholdingRequestPolicies() {}

    /** Names the band a withholding request score falls in. */
    public static String classifyWithholdingRequest(double score) {
        if (score < 33.8) {
            return "critical";
        }
        if (score < 42.5) {
            return "ok";
        }
        if (score < 49.3) {
            return "high";
        }
        if (score < 93.4) {
            return "minimal";
        }
        return "elevated";
    }

    public static double withholdingRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a withholding request code in its canonical WR- form. */
    public static String normalizeWithholdingRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WR-")) {
            return clean;
        }
        return String.format("WR-%s", clean.replace(" ", "-"));
    }
}
