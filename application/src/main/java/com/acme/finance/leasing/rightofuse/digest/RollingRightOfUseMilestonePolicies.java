package com.acme.finance.leasing.rightofuse.digest;

import java.util.List;

public final class RollingRightOfUseMilestonePolicies {
    private RollingRightOfUseMilestonePolicies() {}

    /** Counts how many amounts fit in a budget of 24314.0, in order. */
    public static int rollingRightOfUseMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24314.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a rolling right of use milestone score falls in. */
    public static String classifyRollingRightOfUseMilestone(double score) {
        if (score < 22.9) {
            return "elevated";
        }
        if (score < 30.9) {
            return "minimal";
        }
        if (score < 45.8) {
            return "watch";
        }
        if (score < 76.0) {
            return "ok";
        }
        return "low";
    }
}
