package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AdaptiveValidationSchedulePolicies {
    private AdaptiveValidationSchedulePolicies() {}

    public static String adaptiveValidationScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveValidationSchedule() {
        Policy policy = Retries.defaultPolicy("adaptive-validation-schedule");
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

    /** Names the band a adaptive validation schedule score falls in. */
    public static String classifyAdaptiveValidationSchedule(double score) {
        if (score < 18.1) {
            return "minimal";
        }
        if (score < 81.7) {
            return "watch";
        }
        if (score < 95.5) {
            return "low";
        }
        return "high";
    }
}
