package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquiditySummaryPolicies {
    private LiquiditySummaryPolicies() {}

    /** Puts a liquidity summary code in its canonical LS- form. */
    public static String normalizeLiquiditySummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LS-")) {
            return clean;
        }
        return String.format("LS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a liquidity summary score falls in. */
    public static String classifyLiquiditySummary(double score) {
        if (score < 24.4) {
            return "elevated";
        }
        if (score < 78.1) {
            return "medium";
        }
        return "high";
    }

    public static List<String> mergeLiquiditySummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double liquiditySummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
