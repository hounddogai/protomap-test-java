package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SeasonalEliminationQuotaPolicies {
    private SeasonalEliminationQuotaPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalEliminationQuota() {
        Policy policy = Retries.defaultPolicy("seasonal-elimination-quota");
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

    public static String seasonalEliminationQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
