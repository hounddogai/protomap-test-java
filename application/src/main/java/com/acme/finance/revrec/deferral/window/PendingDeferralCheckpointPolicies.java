package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PendingDeferralCheckpointPolicies {
    private PendingDeferralCheckpointPolicies() {}

    /** Counts how many amounts fit in a budget of 3071.0, in order. */
    public static int pendingDeferralCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3071.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a pending deferral checkpoint score falls in. */
    public static String classifyPendingDeferralCheckpoint(double score) {
        if (score < 36.3) {
            return "medium";
        }
        if (score < 44.9) {
            return "critical";
        }
        if (score < 66.3) {
            return "minimal";
        }
        if (score < 69.2) {
            return "low";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingDeferralCheckpoint() {
        Policy policy = Retries.defaultPolicy("pending-deferral-checkpoint");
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

    public static int pendingDeferralCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
