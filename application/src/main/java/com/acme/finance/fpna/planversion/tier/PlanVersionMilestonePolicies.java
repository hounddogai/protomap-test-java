package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PlanVersionMilestonePolicies {
    private PlanVersionMilestonePolicies() {}

    public static String planVersionMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 95956.0, in order. */
    public static int planVersionMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 95956.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a plan version milestone score falls in. */
    public static String classifyPlanVersionMilestone(double score) {
        if (score < 5.4) {
            return "medium";
        }
        if (score < 31.0) {
            return "low";
        }
        return "ok";
    }

    public static double planVersionMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
