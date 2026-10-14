package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StatutoryReturnSlotPolicies {
    private StatutoryReturnSlotPolicies() {}

    /** Names the band a statutory return slot score falls in. */
    public static String classifyStatutoryReturnSlot(double score) {
        if (score < 55.2) {
            return "medium";
        }
        if (score < 64.1) {
            return "minimal";
        }
        if (score < 72.7) {
            return "low";
        }
        if (score < 92.1) {
            return "ok";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnSlot() {
        Policy policy = Retries.defaultPolicy("statutory-return-slot");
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
