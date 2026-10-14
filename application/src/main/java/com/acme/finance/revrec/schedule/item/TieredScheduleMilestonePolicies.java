package com.acme.finance.revrec.schedule.item;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TieredScheduleMilestonePolicies {
    private TieredScheduleMilestonePolicies() {}

    /** Names the band a tiered schedule milestone score falls in. */
    public static String classifyTieredScheduleMilestone(double score) {
        if (score < 18.9) {
            return "watch";
        }
        if (score < 33.3) {
            return "high";
        }
        if (score < 40.1) {
            return "critical";
        }
        return "minimal";
    }

    public static String tieredScheduleMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 11706.0, in order. */
    public static int tieredScheduleMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11706.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
