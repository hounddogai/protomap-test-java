package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class HeadcountPlanAdjustmentPolicies {
    private HeadcountPlanAdjustmentPolicies() {}

    /** Puts a headcount plan adjustment code in its canonical HPA- form. */
    public static String normalizeHeadcountPlanAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPA-")) {
            return clean;
        }
        return String.format("HPA-%s", clean.replace(" ", "-"));
    }

    public static double headcountPlanAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a headcount plan adjustment score falls in. */
    public static String classifyHeadcountPlanAdjustment(double score) {
        if (score < 24.2) {
            return "watch";
        }
        if (score < 44.3) {
            return "minimal";
        }
        if (score < 88.6) {
            return "medium";
        }
        return "high";
    }
}
