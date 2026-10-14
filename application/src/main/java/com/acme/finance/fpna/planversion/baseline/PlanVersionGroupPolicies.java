package com.acme.finance.fpna.planversion.baseline;

import java.util.Locale;

public final class PlanVersionGroupPolicies {
    private PlanVersionGroupPolicies() {}

    /** Puts a plan version group code in its canonical PVG- form. */
    public static String normalizePlanVersionGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVG-")) {
            return clean;
        }
        return String.format("PVG-%s", clean.replace(" ", "-"));
    }

    /** Names the band a plan version group score falls in. */
    public static String classifyPlanVersionGroup(double score) {
        if (score < 52.3) {
            return "minimal";
        }
        if (score < 74.7) {
            return "medium";
        }
        return "elevated";
    }
}
