package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingProvisionCheckpointPolicies {
    private PendingProvisionCheckpointPolicies() {}

    public static double pendingProvisionCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.53;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergePendingProvisionCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a pending provision checkpoint score falls in. */
    public static String classifyPendingProvisionCheckpoint(double score) {
        if (score < 10.2) {
            return "high";
        }
        if (score < 55.0) {
            return "elevated";
        }
        if (score < 62.3) {
            return "watch";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingProvisionCheckpoint() {
        Policy policy = Retries.defaultPolicy("pending-provision-checkpoint");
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
}
