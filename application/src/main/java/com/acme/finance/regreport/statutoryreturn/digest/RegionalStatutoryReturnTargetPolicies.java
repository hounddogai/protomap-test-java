package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RegionalStatutoryReturnTargetPolicies {
    private RegionalStatutoryReturnTargetPolicies() {}

    public static double regionalStatutoryReturnTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String regionalStatutoryReturnTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalStatutoryReturnTarget() {
        Policy policy = Retries.defaultPolicy("regional-statutory-return-target");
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

    /** Names the band a regional statutory return target score falls in. */
    public static String classifyRegionalStatutoryReturnTarget(double score) {
        if (score < 6.9) {
            return "minimal";
        }
        if (score < 64.3) {
            return "ok";
        }
        if (score < 79.8) {
            return "high";
        }
        return "low";
    }
}
