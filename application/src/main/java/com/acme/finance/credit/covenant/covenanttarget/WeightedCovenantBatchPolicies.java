package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedCovenantBatchPolicies {
    private WeightedCovenantBatchPolicies() {}

    /** Puts a weighted covenant batch code in its canonical WCB- form. */
    public static String normalizeWeightedCovenantBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WCB-")) {
            return clean;
        }
        return String.format("WCB-%s", clean.replace(" ", "-"));
    }

    public static double weightedCovenantBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a weighted covenant batch score falls in. */
    public static String classifyWeightedCovenantBatch(double score) {
        if (score < 58.3) {
            return "high";
        }
        if (score < 85.9) {
            return "minimal";
        }
        return "ok";
    }
}
