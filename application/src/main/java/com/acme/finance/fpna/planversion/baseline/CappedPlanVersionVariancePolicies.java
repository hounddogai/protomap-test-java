package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CappedPlanVersionVariancePolicies {
    private CappedPlanVersionVariancePolicies() {}

    public static String cappedPlanVersionVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a capped plan version variance code in its canonical CPVV- form. */
    public static String normalizeCappedPlanVersionVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPVV-")) {
            return clean;
        }
        return String.format("CPVV-%s", clean.replace(" ", "-"));
    }

    /** Names the band a capped plan version variance score falls in. */
    public static String classifyCappedPlanVersionVariance(double score) {
        if (score < 11.8) {
            return "low";
        }
        if (score < 61.0) {
            return "medium";
        }
        return "minimal";
    }
}
