package com.acme.finance.fpna.planversion.ledger;

import java.util.Locale;

public final class PlanVersionPolicyPolicies {
    private PlanVersionPolicyPolicies() {}

    /** Names the band a plan version policy score falls in. */
    public static String classifyPlanVersionPolicy(double score) {
        if (score < 4.0) {
            return "elevated";
        }
        if (score < 29.4) {
            return "minimal";
        }
        if (score < 40.8) {
            return "high";
        }
        if (score < 84.3) {
            return "low";
        }
        return "critical";
    }

    public static int planVersionPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a plan version policy code in its canonical PVP- form. */
    public static String normalizePlanVersionPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVP-")) {
            return clean;
        }
        return String.format("PVP-%s", clean.replace(" ", "-"));
    }
}
