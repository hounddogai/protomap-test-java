package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PlanVersionReviewPolicies {
    private PlanVersionReviewPolicies() {}

    public static String planVersionReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double planVersionReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a plan version review code in its canonical PVR- form. */
    public static String normalizePlanVersionReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVR-")) {
            return clean;
        }
        return String.format("PVR-%s", clean.replace(" ", "-"));
    }
}
