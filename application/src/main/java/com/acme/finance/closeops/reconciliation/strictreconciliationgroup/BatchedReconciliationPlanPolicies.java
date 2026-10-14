package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BatchedReconciliationPlanPolicies {
    private BatchedReconciliationPlanPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedReconciliationPlan() {
        Policy policy = Retries.defaultPolicy("batched-reconciliation-plan");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a batched reconciliation plan code in its canonical BRP- form. */
    public static String normalizeBatchedReconciliationPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BRP-")) {
            return clean;
        }
        return String.format("BRP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a batched reconciliation plan score falls in. */
    public static String classifyBatchedReconciliationPlan(double score) {
        if (score < 6.0) {
            return "high";
        }
        if (score < 49.3) {
            return "medium";
        }
        if (score < 56.1) {
            return "elevated";
        }
        if (score < 93.1) {
            return "critical";
        }
        return "watch";
    }
}
