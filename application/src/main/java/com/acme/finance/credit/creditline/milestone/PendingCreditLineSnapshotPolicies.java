package com.acme.finance.credit.creditline.milestone;

import java.util.List;

public final class PendingCreditLineSnapshotPolicies {
    private PendingCreditLineSnapshotPolicies() {}

    /** Names the band a pending credit line snapshot score falls in. */
    public static String classifyPendingCreditLineSnapshot(double score) {
        if (score < 24.4) {
            return "ok";
        }
        if (score < 46.6) {
            return "minimal";
        }
        if (score < 51.7) {
            return "high";
        }
        if (score < 58.3) {
            return "elevated";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 3458.0, in order. */
    public static int pendingCreditLineSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3458.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
