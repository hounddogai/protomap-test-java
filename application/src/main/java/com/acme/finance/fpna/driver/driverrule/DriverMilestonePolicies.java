package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DriverMilestonePolicies {
    private DriverMilestonePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDriverMilestone() {
        Policy policy = Retries.defaultPolicy("driver-milestone");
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

    /** Names the band a driver milestone score falls in. */
    public static String classifyDriverMilestone(double score) {
        if (score < 3.7) {
            return "high";
        }
        if (score < 55.4) {
            return "low";
        }
        if (score < 97.1) {
            return "watch";
        }
        return "critical";
    }
}
