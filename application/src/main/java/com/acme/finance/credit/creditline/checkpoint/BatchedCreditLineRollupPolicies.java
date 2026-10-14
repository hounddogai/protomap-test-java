package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BatchedCreditLineRollupPolicies {
    private BatchedCreditLineRollupPolicies() {}

    /** Puts a batched credit line rollup code in its canonical BCLR- form. */
    public static String normalizeBatchedCreditLineRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BCLR-")) {
            return clean;
        }
        return String.format("BCLR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a batched credit line rollup score falls in. */
    public static String classifyBatchedCreditLineRollup(double score) {
        if (score < 26.7) {
            return "critical";
        }
        if (score < 66.5) {
            return "medium";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedCreditLineRollup() {
        Policy policy = Retries.defaultPolicy("batched-credit-line-rollup");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
