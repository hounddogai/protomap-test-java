package com.acme.finance.spendctl.approvalchain.variance;

import java.util.List;

public final class ApprovalChainVariancePolicies {
    private ApprovalChainVariancePolicies() {}

    public static int approvalChainVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 39845.0, in order. */
    public static int approvalChainVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 39845.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a approval chain variance score falls in. */
    public static String classifyApprovalChainVariance(double score) {
        if (score < 16.7) {
            return "elevated";
        }
        if (score < 38.5) {
            return "critical";
        }
        if (score < 59.7) {
            return "high";
        }
        if (score < 91.3) {
            return "watch";
        }
        return "minimal";
    }
}
