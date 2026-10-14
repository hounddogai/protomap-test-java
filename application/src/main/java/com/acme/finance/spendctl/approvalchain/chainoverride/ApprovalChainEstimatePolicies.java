package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ApprovalChainEstimatePolicies {
    private ApprovalChainEstimatePolicies() {}

    /** Counts how many amounts fit in a budget of 35821.0, in order. */
    public static int approvalChainEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 35821.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a approval chain estimate score falls in. */
    public static String classifyApprovalChainEstimate(double score) {
        if (score < 19.7) {
            return "watch";
        }
        if (score < 82.9) {
            return "high";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeApprovalChainEstimate() {
        Policy policy = Retries.defaultPolicy("approval-chain-estimate");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
