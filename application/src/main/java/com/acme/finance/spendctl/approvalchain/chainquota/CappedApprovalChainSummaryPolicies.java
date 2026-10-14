package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CappedApprovalChainSummaryPolicies {
    private CappedApprovalChainSummaryPolicies() {}

    public static int cappedApprovalChainSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 69903.0, in order. */
    public static int cappedApprovalChainSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 69903.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double cappedApprovalChainSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.7;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
