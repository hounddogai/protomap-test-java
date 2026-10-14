package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class GlobalRightOfUseMilestonePolicies {
    private GlobalRightOfUseMilestonePolicies() {}

    /** Counts how many amounts fit in a budget of 99656.0, in order. */
    public static int globalRightOfUseMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99656.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a global right of use milestone score falls in. */
    public static String classifyGlobalRightOfUseMilestone(double score) {
        if (score < 62.4) {
            return "minimal";
        }
        if (score < 99.0) {
            return "elevated";
        }
        return "low";
    }

    public static String globalRightOfUseMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
