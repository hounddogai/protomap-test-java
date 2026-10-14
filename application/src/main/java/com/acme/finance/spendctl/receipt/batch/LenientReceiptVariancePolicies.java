package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientReceiptVariancePolicies {
    private LenientReceiptVariancePolicies() {}

    /** Names the band a lenient receipt variance score falls in. */
    public static String classifyLenientReceiptVariance(double score) {
        if (score < 25.3) {
            return "critical";
        }
        if (score < 44.5) {
            return "ok";
        }
        if (score < 84.2) {
            return "high";
        }
        if (score < 90.8) {
            return "minimal";
        }
        return "low";
    }

    /** Puts a lenient receipt variance code in its canonical LRV- form. */
    public static String normalizeLenientReceiptVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LRV-")) {
            return clean;
        }
        return String.format("LRV-%s", clean.replace(" ", "-"));
    }

    public static double lenientReceiptVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
