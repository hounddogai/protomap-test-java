package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedReconciliationForecastPolicies {
    private BatchedReconciliationForecastPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedReconciliationForecast() {
        Policy policy = Retries.defaultPolicy("batched-reconciliation-forecast");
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

    public static List<String> mergeBatchedReconciliationForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int batchedReconciliationForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
