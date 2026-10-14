package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DistributionMilestonePolicies {
    private DistributionMilestonePolicies() {}

    public static double distributionMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.17;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionMilestone() {
        Policy policy = Retries.defaultPolicy("distribution-milestone");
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

    /** Names the band a distribution milestone score falls in. */
    public static String classifyDistributionMilestone(double score) {
        if (score < 43.3) {
            return "minimal";
        }
        if (score < 80.0) {
            return "high";
        }
        return "watch";
    }
}
