package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LiquidityOverridePolicies {
    private LiquidityOverridePolicies() {}

    public static double liquidityOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a liquidity override score falls in. */
    public static String classifyLiquidityOverride(double score) {
        if (score < 6.2) {
            return "ok";
        }
        if (score < 32.7) {
            return "watch";
        }
        if (score < 71.1) {
            return "low";
        }
        return "elevated";
    }

    /** Puts a liquidity override code in its canonical LO- form. */
    public static String normalizeLiquidityOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LO-")) {
            return clean;
        }
        return String.format("LO-%s", clean.replace(" ", "-"));
    }
}
