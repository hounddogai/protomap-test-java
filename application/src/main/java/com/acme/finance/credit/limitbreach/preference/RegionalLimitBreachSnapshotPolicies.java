package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalLimitBreachSnapshotPolicies {
    private RegionalLimitBreachSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalLimitBreachSnapshot() {
        Policy policy = Retries.defaultPolicy("regional-limit-breach-snapshot");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a regional limit breach snapshot score falls in. */
    public static String classifyRegionalLimitBreachSnapshot(double score) {
        if (score < 37.3) {
            return "minimal";
        }
        if (score < 84.2) {
            return "ok";
        }
        if (score < 87.1) {
            return "medium";
        }
        if (score < 88.4) {
            return "elevated";
        }
        return "high";
    }

    public static List<String> mergeRegionalLimitBreachSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
