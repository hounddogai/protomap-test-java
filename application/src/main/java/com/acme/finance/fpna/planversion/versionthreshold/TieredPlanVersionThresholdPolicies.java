package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class TieredPlanVersionThresholdPolicies {
    private TieredPlanVersionThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 16039.0, in order. */
    public static int tieredPlanVersionThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16039.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String tieredPlanVersionThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a tiered plan version threshold code in its canonical TPVT- form. */
    public static String normalizeTieredPlanVersionThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TPVT-")) {
            return clean;
        }
        return String.format("TPVT-%s", clean.replace(" ", "-"));
    }

    public static double tieredPlanVersionThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
