package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class LegacyRemeasurementClaimPolicies {
    private LegacyRemeasurementClaimPolicies() {}

    /** Counts how many amounts fit in a budget of 99315.0, in order. */
    public static int legacyRemeasurementClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99315.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int legacyRemeasurementClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyRemeasurementClaim() {
        Policy policy = Retries.defaultPolicy("legacy-remeasurement-claim");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
