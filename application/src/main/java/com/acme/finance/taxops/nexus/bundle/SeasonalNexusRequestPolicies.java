package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SeasonalNexusRequestPolicies {
    private SeasonalNexusRequestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalNexusRequest() {
        Policy policy = Retries.defaultPolicy("seasonal-nexus-request");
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

    public static String seasonalNexusRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
