package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalNavBatchPolicies {
    private GlobalNavBatchPolicies() {}

    /** Names the band a global nav batch score falls in. */
    public static String classifyGlobalNavBatch(double score) {
        if (score < 10.3) {
            return "medium";
        }
        if (score < 11.6) {
            return "high";
        }
        if (score < 84.0) {
            return "critical";
        }
        return "elevated";
    }

    public static double globalNavBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeGlobalNavBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalNavBatch() {
        Policy policy = Retries.defaultPolicy("global-nav-batch");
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
}
