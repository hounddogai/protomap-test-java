package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DriverBaselinePolicies {
    private DriverBaselinePolicies() {}

    /** Names the band a driver baseline score falls in. */
    public static String classifyDriverBaseline(double score) {
        if (score < 4.2) {
            return "high";
        }
        if (score < 5.8) {
            return "ok";
        }
        if (score < 41.8) {
            return "minimal";
        }
        if (score < 72.2) {
            return "watch";
        }
        return "critical";
    }

    public static String driverBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDriverBaseline() {
        Policy policy = Retries.defaultPolicy("driver-baseline");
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
