package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LiquidityMilestonePolicies {
    private LiquidityMilestonePolicies() {}

    /** Puts a liquidity milestone code in its canonical LM- form. */
    public static String normalizeLiquidityMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LM-")) {
            return clean;
        }
        return String.format("LM-%s", clean.replace(" ", "-"));
    }

    public static double liquidityMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
