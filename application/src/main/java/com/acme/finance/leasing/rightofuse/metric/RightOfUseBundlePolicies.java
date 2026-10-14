package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RightOfUseBundlePolicies {
    private RightOfUseBundlePolicies() {}

    /** Counts how many amounts fit in a budget of 87401.0, in order. */
    public static int rightOfUseBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87401.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double rightOfUseBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.39;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a right of use bundle score falls in. */
    public static String classifyRightOfUseBundle(double score) {
        if (score < 34.5) {
            return "watch";
        }
        if (score < 57.5) {
            return "minimal";
        }
        return "low";
    }
}
