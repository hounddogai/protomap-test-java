package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedPlanVersionTierPolicies {
    private WeightedPlanVersionTierPolicies() {}

    /** Puts a weighted plan version tier code in its canonical WPVT- form. */
    public static String normalizeWeightedPlanVersionTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WPVT-")) {
            return clean;
        }
        return String.format("WPVT-%s", clean.replace(" ", "-"));
    }

    public static double weightedPlanVersionTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.47;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int weightedPlanVersionTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
