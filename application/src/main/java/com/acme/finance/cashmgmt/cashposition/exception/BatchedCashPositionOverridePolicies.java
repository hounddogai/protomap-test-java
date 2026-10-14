package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedCashPositionOverridePolicies {
    private BatchedCashPositionOverridePolicies() {}

    /** Names the band a batched cash position override score falls in. */
    public static String classifyBatchedCashPositionOverride(double score) {
        if (score < 58.7) {
            return "medium";
        }
        if (score < 76.5) {
            return "critical";
        }
        return "elevated";
    }

    public static List<String> mergeBatchedCashPositionOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedCashPositionOverride() {
        Policy policy = Retries.defaultPolicy("batched-cash-position-override");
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
}
