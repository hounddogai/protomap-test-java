package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FundSnapshotPolicies {
    private FundSnapshotPolicies() {}

    /** Names the band a fund snapshot score falls in. */
    public static String classifyFundSnapshot(double score) {
        if (score < 40.6) {
            return "elevated";
        }
        if (score < 66.1) {
            return "critical";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 16723.0, in order. */
    public static int fundSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16723.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double fundSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.1;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
