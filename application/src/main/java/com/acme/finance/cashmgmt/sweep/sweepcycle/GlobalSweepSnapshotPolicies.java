package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalSweepSnapshotPolicies {
    private GlobalSweepSnapshotPolicies() {}

    public static List<String> mergeGlobalSweepSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a global sweep snapshot score falls in. */
    public static String classifyGlobalSweepSnapshot(double score) {
        if (score < 18.9) {
            return "critical";
        }
        if (score < 53.2) {
            return "elevated";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalSweepSnapshot() {
        Policy policy = Retries.defaultPolicy("global-sweep-snapshot");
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
