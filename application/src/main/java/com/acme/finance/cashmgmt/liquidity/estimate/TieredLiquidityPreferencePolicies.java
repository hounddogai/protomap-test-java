package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TieredLiquidityPreferencePolicies {
    private TieredLiquidityPreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 69904.0, in order. */
    public static int tieredLiquidityPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 69904.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a tiered liquidity preference score falls in. */
    public static String classifyTieredLiquidityPreference(double score) {
        if (score < 15.5) {
            return "critical";
        }
        if (score < 44.7) {
            return "ok";
        }
        if (score < 53.5) {
            return "medium";
        }
        if (score < 66.9) {
            return "elevated";
        }
        return "high";
    }

    public static int tieredLiquidityPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static List<String> mergeTieredLiquidityPreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
