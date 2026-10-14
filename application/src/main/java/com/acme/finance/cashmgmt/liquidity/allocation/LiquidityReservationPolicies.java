package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LiquidityReservationPolicies {
    private LiquidityReservationPolicies() {}

    public static List<String> mergeLiquidityReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a liquidity reservation score falls in. */
    public static String classifyLiquidityReservation(double score) {
        if (score < 52.9) {
            return "watch";
        }
        if (score < 59.9) {
            return "ok";
        }
        if (score < 75.4) {
            return "elevated";
        }
        if (score < 86.5) {
            return "minimal";
        }
        return "high";
    }

    public static double liquidityReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 85362.0, in order. */
    public static int liquidityReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85362.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
