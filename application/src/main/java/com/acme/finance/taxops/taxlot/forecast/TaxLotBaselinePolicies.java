package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class TaxLotBaselinePolicies {
    private TaxLotBaselinePolicies() {}

    public static double taxLotBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a tax lot baseline score falls in. */
    public static String classifyTaxLotBaseline(double score) {
        if (score < 25.3) {
            return "medium";
        }
        if (score < 58.8) {
            return "ok";
        }
        if (score < 89.6) {
            return "critical";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotBaseline() {
        Policy policy = Retries.defaultPolicy("tax-lot-baseline");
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
}
