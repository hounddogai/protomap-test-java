package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class BatchedCollateralSegmentPolicies {
    private BatchedCollateralSegmentPolicies() {}

    public static int batchedCollateralSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 60732.0, in order. */
    public static int batchedCollateralSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60732.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedCollateralSegment() {
        Policy policy = Retries.defaultPolicy("batched-collateral-segment");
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

    /** Puts a batched collateral segment code in its canonical BCS- form. */
    public static String normalizeBatchedCollateralSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BCS-")) {
            return clean;
        }
        return String.format("BCS-%s", clean.replace(" ", "-"));
    }
}
