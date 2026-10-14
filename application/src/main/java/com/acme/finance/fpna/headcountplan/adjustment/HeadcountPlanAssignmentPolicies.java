package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class HeadcountPlanAssignmentPolicies {
    private HeadcountPlanAssignmentPolicies() {}

    public static double headcountPlanAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.08;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a headcount plan assignment code in its canonical HPA- form. */
    public static String normalizeHeadcountPlanAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPA-")) {
            return clean;
        }
        return String.format("HPA-%s", clean.replace(" ", "-"));
    }
}
