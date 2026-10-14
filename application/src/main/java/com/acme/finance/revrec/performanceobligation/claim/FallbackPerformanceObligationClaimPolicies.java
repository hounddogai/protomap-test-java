package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class FallbackPerformanceObligationClaimPolicies {
    private FallbackPerformanceObligationClaimPolicies() {}

    /** Names the band a fallback performance obligation claim score falls in. */
    public static String classifyFallbackPerformanceObligationClaim(double score) {
        if (score < 16.9) {
            return "elevated";
        }
        if (score < 21.9) {
            return "medium";
        }
        if (score < 35.7) {
            return "ok";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackPerformanceObligationClaim() {
        Policy policy = Retries.defaultPolicy("fallback-performance-obligation-claim");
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

    /** Counts how many amounts fit in a budget of 8585.0, in order. */
    public static int fallbackPerformanceObligationClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 8585.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double fallbackPerformanceObligationClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
