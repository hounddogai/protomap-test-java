package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class TieredFundDigestPolicies {
    private TieredFundDigestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredFundDigest() {
        Policy policy = Retries.defaultPolicy("tiered-fund-digest");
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

    public static double tieredFundDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.52;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
