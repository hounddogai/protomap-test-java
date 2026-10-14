package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LimitBreachClaimPolicies {
    private LimitBreachClaimPolicies() {}

    /** Names the band a limit breach claim score falls in. */
    public static String classifyLimitBreachClaim(double score) {
        if (score < 9.6) {
            return "critical";
        }
        if (score < 40.6) {
            return "medium";
        }
        if (score < 59.6) {
            return "low";
        }
        if (score < 99.8) {
            return "high";
        }
        return "ok";
    }

    public static String limitBreachClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double limitBreachClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLimitBreachClaim() {
        Policy policy = Retries.defaultPolicy("limit-breach-claim");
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
}
