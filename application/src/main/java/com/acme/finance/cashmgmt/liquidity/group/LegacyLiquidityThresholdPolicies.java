package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LegacyLiquidityThresholdPolicies {
    private LegacyLiquidityThresholdPolicies() {}

    /** Puts a legacy liquidity threshold code in its canonical LLT- form. */
    public static String normalizeLegacyLiquidityThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LLT-")) {
            return clean;
        }
        return String.format("LLT-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 66582.0, in order. */
    public static int legacyLiquidityThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66582.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double legacyLiquidityThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
