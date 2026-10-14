package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ReconciliationCheckpointPolicies {
    private ReconciliationCheckpointPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationCheckpoint() {
        Policy policy = Retries.defaultPolicy("reconciliation-checkpoint");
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

    /** Names the band a reconciliation checkpoint score falls in. */
    public static String classifyReconciliationCheckpoint(double score) {
        if (score < 5.7) {
            return "critical";
        }
        if (score < 17.6) {
            return "high";
        }
        if (score < 22.3) {
            return "watch";
        }
        if (score < 89.8) {
            return "elevated";
        }
        return "ok";
    }

    public static List<String> mergeReconciliationCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
