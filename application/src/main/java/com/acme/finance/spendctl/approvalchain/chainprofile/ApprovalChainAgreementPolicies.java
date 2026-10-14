package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ApprovalChainAgreementPolicies {
    private ApprovalChainAgreementPolicies() {}

    public static String approvalChainAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 54060.0, in order. */
    public static int approvalChainAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54060.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a approval chain agreement score falls in. */
    public static String classifyApprovalChainAgreement(double score) {
        if (score < 7.1) {
            return "critical";
        }
        if (score < 60.3) {
            return "elevated";
        }
        if (score < 67.1) {
            return "ok";
        }
        if (score < 93.2) {
            return "medium";
        }
        return "low";
    }
}
