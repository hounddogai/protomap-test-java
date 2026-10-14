package com.acme.finance.credit.creditline.target;

import java.util.Locale;

public final class WeightedCreditLineTargetPolicies {
    private WeightedCreditLineTargetPolicies() {}

    /** Puts a weighted credit line target code in its canonical WCLT- form. */
    public static String normalizeWeightedCreditLineTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WCLT-")) {
            return clean;
        }
        return String.format("WCLT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a weighted credit line target score falls in. */
    public static String classifyWeightedCreditLineTarget(double score) {
        if (score < 20.7) {
            return "watch";
        }
        if (score < 44.4) {
            return "elevated";
        }
        return "minimal";
    }
}
