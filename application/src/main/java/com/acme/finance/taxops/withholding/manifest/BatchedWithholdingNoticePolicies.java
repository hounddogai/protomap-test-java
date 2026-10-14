package com.acme.finance.taxops.withholding.manifest;

import java.util.List;

public final class BatchedWithholdingNoticePolicies {
    private BatchedWithholdingNoticePolicies() {}

    /** Counts how many amounts fit in a budget of 57302.0, in order. */
    public static int batchedWithholdingNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57302.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a batched withholding notice score falls in. */
    public static String classifyBatchedWithholdingNotice(double score) {
        if (score < 6.2) {
            return "medium";
        }
        if (score < 52.6) {
            return "high";
        }
        if (score < 64.1) {
            return "critical";
        }
        return "elevated";
    }
}
