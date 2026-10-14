package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainBatchPolicies {
    private ApprovalChainBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 99676.0, in order. */
    public static int approvalChainBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99676.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a approval chain batch score falls in. */
    public static String classifyApprovalChainBatch(double score) {
        if (score < 50.8) {
            return "watch";
        }
        if (score < 81.2) {
            return "medium";
        }
        if (score < 85.3) {
            return "low";
        }
        return "critical";
    }

    /** Puts a approval chain batch code in its canonical ACB- form. */
    public static String normalizeApprovalChainBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACB-")) {
            return clean;
        }
        return String.format("ACB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeApprovalChainBatch() {
        Policy policy = Retries.defaultPolicy("approval-chain-batch");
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
