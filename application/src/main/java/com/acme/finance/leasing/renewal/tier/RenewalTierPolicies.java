package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RenewalTierPolicies {
    private RenewalTierPolicies() {}

    public static double renewalTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a renewal tier score falls in. */
    public static String classifyRenewalTier(double score) {
        if (score < 41.8) {
            return "watch";
        }
        if (score < 87.1) {
            return "elevated";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRenewalTier() {
        Policy policy = Retries.defaultPolicy("renewal-tier");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
