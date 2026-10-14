package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RightOfUseSnapshotPolicies {
    private RightOfUseSnapshotPolicies() {}

    /** Counts how many amounts fit in a budget of 60907.0, in order. */
    public static int rightOfUseSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60907.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String rightOfUseSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a right of use snapshot score falls in. */
    public static String classifyRightOfUseSnapshot(double score) {
        if (score < 28.8) {
            return "high";
        }
        if (score < 29.3) {
            return "elevated";
        }
        if (score < 55.3) {
            return "watch";
        }
        return "ok";
    }
}
