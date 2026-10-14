package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StandalonePriceClaimPolicies {
    private StandalonePriceClaimPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceClaim() {
        Policy policy = Retries.defaultPolicy("standalone-price-claim");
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

    public static double standalonePriceClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int standalonePriceClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a standalone price claim score falls in. */
    public static String classifyStandalonePriceClaim(double score) {
        if (score < 3.5) {
            return "critical";
        }
        if (score < 13.3) {
            return "low";
        }
        return "high";
    }
}
