package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveDeferralMappingPolicies {
    private AdaptiveDeferralMappingPolicies() {}

    /** Puts a adaptive deferral mapping code in its canonical ADM- form. */
    public static String normalizeAdaptiveDeferralMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ADM-")) {
            return clean;
        }
        return String.format("ADM-%s", clean.replace(" ", "-"));
    }

    public static int adaptiveDeferralMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static double adaptiveDeferralMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.08;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String adaptiveDeferralMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
