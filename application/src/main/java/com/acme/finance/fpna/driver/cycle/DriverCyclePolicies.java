package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DriverCyclePolicies {
    private DriverCyclePolicies() {}

    /** Names the band a driver cycle score falls in. */
    public static String classifyDriverCycle(double score) {
        if (score < 22.2) {
            return "critical";
        }
        if (score < 56.7) {
            return "watch";
        }
        if (score < 59.6) {
            return "ok";
        }
        if (score < 81.5) {
            return "medium";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDriverCycle() {
        Policy policy = Retries.defaultPolicy("driver-cycle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int driverCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static String driverCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
