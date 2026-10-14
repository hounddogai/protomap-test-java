package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class VarianceSlotPolicies {
    private VarianceSlotPolicies() {}

    /** Names the band a variance slot score falls in. */
    public static String classifyVarianceSlot(double score) {
        if (score < 22.2) {
            return "medium";
        }
        if (score < 43.7) {
            return "watch";
        }
        return "minimal";
    }

    /** Puts a variance slot code in its canonical VS- form. */
    public static String normalizeVarianceSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VS-")) {
            return clean;
        }
        return String.format("VS-%s", clean.replace(" ", "-"));
    }

    public static String varianceSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
