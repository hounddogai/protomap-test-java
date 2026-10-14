package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ScheduledPlanVersionTierPolicies {
    private ScheduledPlanVersionTierPolicies() {}

    public static String scheduledPlanVersionTierBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a scheduled plan version tier score falls in. */
    public static String classifyScheduledPlanVersionTier(double score) {
        if (score < 1.0) {
            return "watch";
        }
        if (score < 40.9) {
            return "high";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 35841.0, in order. */
    public static int scheduledPlanVersionTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 35841.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a scheduled plan version tier code in its canonical SPVT- form. */
    public static String normalizeScheduledPlanVersionTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPVT-")) {
            return clean;
        }
        return String.format("SPVT-%s", clean.replace(" ", "-"));
    }
}
