package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SweepTierPolicies {
    private SweepTierPolicies() {}

    /** Puts a sweep tier code in its canonical ST- form. */
    public static String normalizeSweepTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ST-")) {
            return clean;
        }
        return String.format("ST-%s", clean.replace(" ", "-"));
    }

    public static String sweepTierBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a sweep tier score falls in. */
    public static String classifySweepTier(double score) {
        if (score < 18.6) {
            return "high";
        }
        if (score < 29.5) {
            return "low";
        }
        if (score < 49.9) {
            return "elevated";
        }
        return "medium";
    }
}
