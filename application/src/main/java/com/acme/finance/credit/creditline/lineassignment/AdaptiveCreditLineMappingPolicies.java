package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveCreditLineMappingPolicies {
    private AdaptiveCreditLineMappingPolicies() {}

    /** Puts a adaptive credit line mapping code in its canonical ACLM- form. */
    public static String normalizeAdaptiveCreditLineMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACLM-")) {
            return clean;
        }
        return String.format("ACLM-%s", clean.replace(" ", "-"));
    }

    public static String adaptiveCreditLineMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a adaptive credit line mapping score falls in. */
    public static String classifyAdaptiveCreditLineMapping(double score) {
        if (score < 9.9) {
            return "elevated";
        }
        if (score < 38.9) {
            return "low";
        }
        if (score < 49.6) {
            return "high";
        }
        if (score < 51.8) {
            return "watch";
        }
        return "medium";
    }
}
