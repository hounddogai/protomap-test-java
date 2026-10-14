package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AdaptiveProvisionCheckpointPolicies {
    private AdaptiveProvisionCheckpointPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveProvisionCheckpoint() {
        Policy policy = Retries.defaultPolicy("adaptive-provision-checkpoint");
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

    /** Names the band a adaptive provision checkpoint score falls in. */
    public static String classifyAdaptiveProvisionCheckpoint(double score) {
        if (score < 18.2) {
            return "high";
        }
        if (score < 57.9) {
            return "low";
        }
        return "ok";
    }

    public static String adaptiveProvisionCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double adaptiveProvisionCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
