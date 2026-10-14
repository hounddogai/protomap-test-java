package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StandalonePriceBaselinePolicies {
    private StandalonePriceBaselinePolicies() {}

    public static String standalonePriceBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceBaseline() {
        Policy policy = Retries.defaultPolicy("standalone-price-baseline");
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

    public static double standalonePriceBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a standalone price baseline score falls in. */
    public static String classifyStandalonePriceBaseline(double score) {
        if (score < 37.8) {
            return "medium";
        }
        if (score < 81.2) {
            return "minimal";
        }
        if (score < 98.7) {
            return "critical";
        }
        return "ok";
    }
}
