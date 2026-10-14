package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnMetricPolicies {
    private StatutoryReturnMetricPolicies() {}

    public static List<String> mergeStatutoryReturnMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnMetric() {
        Policy policy = Retries.defaultPolicy("statutory-return-metric");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a statutory return metric score falls in. */
    public static String classifyStatutoryReturnMetric(double score) {
        if (score < 14.1) {
            return "low";
        }
        if (score < 27.5) {
            return "critical";
        }
        if (score < 68.8) {
            return "high";
        }
        return "minimal";
    }

    public static int statutoryReturnMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
