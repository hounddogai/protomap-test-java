package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PlanVersionSlotPolicies {
    private PlanVersionSlotPolicies() {}

    public static double planVersionSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.38;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a plan version slot code in its canonical PVS- form. */
    public static String normalizePlanVersionSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVS-")) {
            return clean;
        }
        return String.format("PVS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 26857.0, in order. */
    public static int planVersionSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26857.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a plan version slot score falls in. */
    public static String classifyPlanVersionSlot(double score) {
        if (score < 22.4) {
            return "critical";
        }
        if (score < 39.0) {
            return "low";
        }
        if (score < 61.0) {
            return "medium";
        }
        if (score < 66.4) {
            return "high";
        }
        return "elevated";
    }
}
