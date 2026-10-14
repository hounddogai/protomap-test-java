package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SeasonalLiquidityCheckpointPolicies {
    private SeasonalLiquidityCheckpointPolicies() {}

    /** Counts how many amounts fit in a budget of 76332.0, in order. */
    public static int seasonalLiquidityCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76332.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a seasonal liquidity checkpoint score falls in. */
    public static String classifySeasonalLiquidityCheckpoint(double score) {
        if (score < 15.5) {
            return "ok";
        }
        if (score < 36.7) {
            return "medium";
        }
        if (score < 44.9) {
            return "watch";
        }
        if (score < 57.8) {
            return "minimal";
        }
        return "low";
    }

    public static double seasonalLiquidityCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a seasonal liquidity checkpoint code in its canonical SLC- form. */
    public static String normalizeSeasonalLiquidityCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLC-")) {
            return clean;
        }
        return String.format("SLC-%s", clean.replace(" ", "-"));
    }
}
