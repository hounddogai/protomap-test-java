package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class NavBatchPolicies {
    private NavBatchPolicies() {}

    /** Names the band a nav batch score falls in. */
    public static String classifyNavBatch(double score) {
        if (score < 13.2) {
            return "watch";
        }
        if (score < 38.7) {
            return "high";
        }
        if (score < 53.9) {
            return "low";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeNavBatch() {
        Policy policy = Retries.defaultPolicy("nav-batch");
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

    public static List<String> mergeNavBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
