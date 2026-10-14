package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RollingNexusMappingPolicies {
    private RollingNexusMappingPolicies() {}

    public static String rollingNexusMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingNexusMapping() {
        Policy policy = Retries.defaultPolicy("rolling-nexus-mapping");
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

    /** Names the band a rolling nexus mapping score falls in. */
    public static String classifyRollingNexusMapping(double score) {
        if (score < 30.4) {
            return "low";
        }
        if (score < 35.2) {
            return "high";
        }
        if (score < 36.4) {
            return "medium";
        }
        return "elevated";
    }
}
