package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LiquidityDigestPolicies {
    private LiquidityDigestPolicies() {}

    public static double liquidityDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a liquidity digest code in its canonical LD- form. */
    public static String normalizeLiquidityDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LD-")) {
            return clean;
        }
        return String.format("LD-%s", clean.replace(" ", "-"));
    }

    /** Names the band a liquidity digest score falls in. */
    public static String classifyLiquidityDigest(double score) {
        if (score < 1.4) {
            return "low";
        }
        if (score < 62.8) {
            return "watch";
        }
        return "minimal";
    }

    public static int liquidityDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
