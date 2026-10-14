package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DefaultTaxLotMappingPolicies {
    private DefaultTaxLotMappingPolicies() {}

    /** Names the band a default tax lot mapping score falls in. */
    public static String classifyDefaultTaxLotMapping(double score) {
        if (score < 43.2) {
            return "minimal";
        }
        if (score < 71.6) {
            return "critical";
        }
        if (score < 77.1) {
            return "low";
        }
        if (score < 92.5) {
            return "ok";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultTaxLotMapping() {
        Policy policy = Retries.defaultPolicy("default-tax-lot-mapping");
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

    public static double defaultTaxLotMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
