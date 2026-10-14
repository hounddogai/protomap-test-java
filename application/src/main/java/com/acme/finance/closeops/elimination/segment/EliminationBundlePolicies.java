package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class EliminationBundlePolicies {
    private EliminationBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeEliminationBundle() {
        Policy policy = Retries.defaultPolicy("elimination-bundle");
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

    public static int eliminationBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static List<String> mergeEliminationBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a elimination bundle score falls in. */
    public static String classifyEliminationBundle(double score) {
        if (score < 27.0) {
            return "minimal";
        }
        if (score < 56.7) {
            return "low";
        }
        if (score < 77.5) {
            return "elevated";
        }
        return "critical";
    }
}
