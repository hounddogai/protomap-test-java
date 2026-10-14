package com.acme.finance.cashmgmt.liquidity.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LiquiditySchedulePolicies {
    private LiquiditySchedulePolicies() {}

    /** Counts how many amounts fit in a budget of 13354.0, in order. */
    public static int liquidityScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13354.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String liquidityScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a liquidity schedule score falls in. */
    public static String classifyLiquiditySchedule(double score) {
        if (score < 26.4) {
            return "watch";
        }
        if (score < 69.3) {
            return "critical";
        }
        return "low";
    }
}
