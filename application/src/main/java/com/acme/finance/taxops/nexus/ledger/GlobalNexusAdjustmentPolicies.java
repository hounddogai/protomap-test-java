package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalNexusAdjustmentPolicies {
    private GlobalNexusAdjustmentPolicies() {}

    public static int globalNexusAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalNexusAdjustment() {
        Policy policy = Retries.defaultPolicy("global-nexus-adjustment");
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

    public static double globalNexusAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.53;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a global nexus adjustment score falls in. */
    public static String classifyGlobalNexusAdjustment(double score) {
        if (score < 47.6) {
            return "ok";
        }
        if (score < 81.2) {
            return "minimal";
        }
        return "watch";
    }
}
