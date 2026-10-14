package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FilingExceptionPolicies {
    private FilingExceptionPolicies() {}

    public static double filingExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a filing exception score falls in. */
    public static String classifyFilingException(double score) {
        if (score < 14.3) {
            return "watch";
        }
        if (score < 43.1) {
            return "low";
        }
        if (score < 59.3) {
            return "critical";
        }
        if (score < 77.5) {
            return "ok";
        }
        return "medium";
    }

    public static String filingExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingException() {
        Policy policy = Retries.defaultPolicy("filing-exception");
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
}
