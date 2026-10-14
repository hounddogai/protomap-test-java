package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LiquidityPreferencePolicies {
    private LiquidityPreferencePolicies() {}

    public static double liquidityPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 5024.0, in order. */
    public static int liquidityPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5024.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String liquidityPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a liquidity preference score falls in. */
    public static String classifyLiquidityPreference(double score) {
        if (score < 9.2) {
            return "watch";
        }
        if (score < 69.4) {
            return "minimal";
        }
        if (score < 80.4) {
            return "high";
        }
        return "ok";
    }
}
