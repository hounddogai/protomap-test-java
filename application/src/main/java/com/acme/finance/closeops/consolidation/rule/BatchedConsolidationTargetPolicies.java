package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BatchedConsolidationTargetPolicies {
    private BatchedConsolidationTargetPolicies() {}

    /** Puts a batched consolidation target code in its canonical BCT- form. */
    public static String normalizeBatchedConsolidationTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BCT-")) {
            return clean;
        }
        return String.format("BCT-%s", clean.replace(" ", "-"));
    }

    public static String batchedConsolidationTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int batchedConsolidationTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedConsolidationTarget() {
        Policy policy = Retries.defaultPolicy("batched-consolidation-target");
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
