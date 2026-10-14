package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LimitBreachSlotPolicies {
    private LimitBreachSlotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLimitBreachSlot() {
        Policy policy = Retries.defaultPolicy("limit-breach-slot");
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

    /** Names the band a limit breach slot score falls in. */
    public static String classifyLimitBreachSlot(double score) {
        if (score < 24.5) {
            return "high";
        }
        if (score < 41.5) {
            return "critical";
        }
        if (score < 44.9) {
            return "watch";
        }
        if (score < 50.7) {
            return "elevated";
        }
        return "ok";
    }

    public static double limitBreachSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String limitBreachSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
