package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ApprovalChainClaimPolicies {
    private ApprovalChainClaimPolicies() {}

    public static String approvalChainClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 44895.0, in order. */
    public static int approvalChainClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44895.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a approval chain claim score falls in. */
    public static String classifyApprovalChainClaim(double score) {
        if (score < 19.5) {
            return "watch";
        }
        if (score < 47.0) {
            return "ok";
        }
        if (score < 67.9) {
            return "critical";
        }
        if (score < 91.1) {
            return "medium";
        }
        return "elevated";
    }
}
