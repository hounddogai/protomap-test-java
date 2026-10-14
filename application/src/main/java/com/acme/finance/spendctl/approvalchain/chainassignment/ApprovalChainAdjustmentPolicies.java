package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ApprovalChainAdjustmentPolicies {
    private ApprovalChainAdjustmentPolicies() {}

    public static double approvalChainAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 10496.0, in order. */
    public static int approvalChainAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10496.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
