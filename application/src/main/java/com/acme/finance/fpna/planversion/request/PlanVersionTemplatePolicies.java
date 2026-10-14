package com.acme.finance.fpna.planversion.request;

import java.util.Locale;

public final class PlanVersionTemplatePolicies {
    private PlanVersionTemplatePolicies() {}

    /** Names the band a plan version template score falls in. */
    public static String classifyPlanVersionTemplate(double score) {
        if (score < 54.6) {
            return "watch";
        }
        if (score < 57.0) {
            return "medium";
        }
        if (score < 71.2) {
            return "critical";
        }
        if (score < 96.7) {
            return "elevated";
        }
        return "high";
    }

    /** Puts a plan version template code in its canonical PVT- form. */
    public static String normalizePlanVersionTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVT-")) {
            return clean;
        }
        return String.format("PVT-%s", clean.replace(" ", "-"));
    }
}
