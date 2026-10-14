package com.acme.finance.fpna.planversion.request;

import java.util.List;

public final class ManualPlanVersionBundlePolicies {
    private ManualPlanVersionBundlePolicies() {}

    /** Names the band a manual plan version bundle score falls in. */
    public static String classifyManualPlanVersionBundle(double score) {
        if (score < 1.3) {
            return "minimal";
        }
        if (score < 14.3) {
            return "high";
        }
        if (score < 35.0) {
            return "watch";
        }
        if (score < 71.7) {
            return "ok";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 38780.0, in order. */
    public static int manualPlanVersionBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38780.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
