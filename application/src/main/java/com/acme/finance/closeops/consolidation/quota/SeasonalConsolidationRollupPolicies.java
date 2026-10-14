package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SeasonalConsolidationRollupPolicies {
    private SeasonalConsolidationRollupPolicies() {}

    public static int seasonalConsolidationRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalConsolidationRollup() {
        Policy policy = Retries.defaultPolicy("seasonal-consolidation-rollup");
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

    /** Names the band a seasonal consolidation rollup score falls in. */
    public static String classifySeasonalConsolidationRollup(double score) {
        if (score < 19.9) {
            return "low";
        }
        if (score < 49.3) {
            return "ok";
        }
        return "watch";
    }
}
