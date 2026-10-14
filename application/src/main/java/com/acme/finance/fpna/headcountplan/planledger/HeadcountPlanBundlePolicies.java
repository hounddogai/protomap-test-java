package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class HeadcountPlanBundlePolicies {
    private HeadcountPlanBundlePolicies() {}

    public static String headcountPlanBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a headcount plan bundle score falls in. */
    public static String classifyHeadcountPlanBundle(double score) {
        if (score < 44.8) {
            return "medium";
        }
        if (score < 47.3) {
            return "low";
        }
        if (score < 53.3) {
            return "elevated";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 86106.0, in order. */
    public static int headcountPlanBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86106.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
