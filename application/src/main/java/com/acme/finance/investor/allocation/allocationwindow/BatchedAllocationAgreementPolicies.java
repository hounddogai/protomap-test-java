package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BatchedAllocationAgreementPolicies {
    private BatchedAllocationAgreementPolicies() {}

    public static String batchedAllocationAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedAllocationAgreement() {
        Policy policy = Retries.defaultPolicy("batched-allocation-agreement");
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

    /** Names the band a batched allocation agreement score falls in. */
    public static String classifyBatchedAllocationAgreement(double score) {
        if (score < 2.7) {
            return "elevated";
        }
        if (score < 22.3) {
            return "critical";
        }
        if (score < 27.7) {
            return "watch";
        }
        return "ok";
    }

    public static int batchedAllocationAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
