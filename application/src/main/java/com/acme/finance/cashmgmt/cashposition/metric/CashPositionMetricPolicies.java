package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionMetricPolicies {
    private CashPositionMetricPolicies() {}

    public static List<String> mergeCashPositionMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a cash position metric score falls in. */
    public static String classifyCashPositionMetric(double score) {
        if (score < 87.3) {
            return "low";
        }
        if (score < 93.9) {
            return "elevated";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCashPositionMetric() {
        Policy policy = Retries.defaultPolicy("cash-position-metric");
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

    public static int cashPositionMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
