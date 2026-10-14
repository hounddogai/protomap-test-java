package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AdaptiveRightOfUseSchedulePolicies {
    private AdaptiveRightOfUseSchedulePolicies() {}

    /** Names the band a adaptive right of use schedule score falls in. */
    public static String classifyAdaptiveRightOfUseSchedule(double score) {
        if (score < 21.6) {
            return "high";
        }
        if (score < 61.8) {
            return "watch";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveRightOfUseSchedule() {
        Policy policy = Retries.defaultPolicy("adaptive-right-of-use-schedule");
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
}
