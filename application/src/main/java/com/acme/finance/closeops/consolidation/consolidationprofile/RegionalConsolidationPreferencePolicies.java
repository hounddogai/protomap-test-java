package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RegionalConsolidationPreferencePolicies {
    private RegionalConsolidationPreferencePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalConsolidationPreference() {
        Policy policy = Retries.defaultPolicy("regional-consolidation-preference");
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

    /** Names the band a regional consolidation preference score falls in. */
    public static String classifyRegionalConsolidationPreference(double score) {
        if (score < 33.4) {
            return "watch";
        }
        if (score < 41.2) {
            return "ok";
        }
        if (score < 43.7) {
            return "low";
        }
        return "minimal";
    }
}
