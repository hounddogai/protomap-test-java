package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingCommitmentSnapshotPolicies {
    private PendingCommitmentSnapshotPolicies() {}

    public static List<String> mergePendingCommitmentSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double pendingCommitmentSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.77;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a pending commitment snapshot score falls in. */
    public static String classifyPendingCommitmentSnapshot(double score) {
        if (score < 6.6) {
            return "ok";
        }
        if (score < 67.4) {
            return "critical";
        }
        if (score < 82.2) {
            return "low";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingCommitmentSnapshot() {
        Policy policy = Retries.defaultPolicy("pending-commitment-snapshot");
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
