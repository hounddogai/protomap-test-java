package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class BatchedRatingBatchPolicies {
    private BatchedRatingBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 39857.0, in order. */
    public static int batchedRatingBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 39857.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a batched rating batch score falls in. */
    public static String classifyBatchedRatingBatch(double score) {
        if (score < 78.3) {
            return "medium";
        }
        if (score < 95.2) {
            return "minimal";
        }
        return "watch";
    }

    /** Puts a batched rating batch code in its canonical BRB- form. */
    public static String normalizeBatchedRatingBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BRB-")) {
            return clean;
        }
        return String.format("BRB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedRatingBatch() {
        Policy policy = Retries.defaultPolicy("batched-rating-batch");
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
