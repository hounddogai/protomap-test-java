package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StandalonePriceTemplatePolicies {
    private StandalonePriceTemplatePolicies() {}

    public static String standalonePriceTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceTemplate() {
        Policy policy = Retries.defaultPolicy("standalone-price-template");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a standalone price template score falls in. */
    public static String classifyStandalonePriceTemplate(double score) {
        if (score < 56.3) {
            return "ok";
        }
        if (score < 60.2) {
            return "high";
        }
        return "low";
    }
}
