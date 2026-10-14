package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class FallbackCollateralThresholdPolicies {
    private FallbackCollateralThresholdPolicies() {}

    /** Names the band a fallback collateral threshold score falls in. */
    public static String classifyFallbackCollateralThreshold(double score) {
        if (score < 6.5) {
            return "ok";
        }
        if (score < 54.4) {
            return "high";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackCollateralThreshold() {
        Policy policy = Retries.defaultPolicy("fallback-collateral-threshold");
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

    /** Counts how many amounts fit in a budget of 88172.0, in order. */
    public static int fallbackCollateralThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 88172.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
