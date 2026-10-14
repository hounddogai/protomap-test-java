package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedPolicyBreachDraftPolicies {
    private WeightedPolicyBreachDraftPolicies() {}

    /** Puts a weighted policy breach draft code in its canonical WPBD- form. */
    public static String normalizeWeightedPolicyBreachDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WPBD-")) {
            return clean;
        }
        return String.format("WPBD-%s", clean.replace(" ", "-"));
    }

    public static double weightedPolicyBreachDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int weightedPolicyBreachDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
