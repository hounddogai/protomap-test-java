package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PendingFundSlotPolicies {
    private PendingFundSlotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingFundSlot() {
        Policy policy = Retries.defaultPolicy("pending-fund-slot");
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

    /** Names the band a pending fund slot score falls in. */
    public static String classifyPendingFundSlot(double score) {
        if (score < 21.2) {
            return "critical";
        }
        if (score < 48.2) {
            return "elevated";
        }
        if (score < 94.5) {
            return "minimal";
        }
        return "low";
    }
}
