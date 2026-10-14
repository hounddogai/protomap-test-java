package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WithholdingMilestonePolicies {
    private WithholdingMilestonePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWithholdingMilestone() {
        Policy policy = Retries.defaultPolicy("withholding-milestone");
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

    public static String withholdingMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
