package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SeasonalNavMappingPolicies {
    private SeasonalNavMappingPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalNavMapping() {
        Policy policy = Retries.defaultPolicy("seasonal-nav-mapping");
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

    /** Names the band a seasonal nav mapping score falls in. */
    public static String classifySeasonalNavMapping(double score) {
        if (score < 37.5) {
            return "high";
        }
        if (score < 67.2) {
            return "ok";
        }
        if (score < 80.2) {
            return "watch";
        }
        return "critical";
    }
}
