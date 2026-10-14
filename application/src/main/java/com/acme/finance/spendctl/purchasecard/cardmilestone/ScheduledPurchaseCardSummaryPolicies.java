package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ScheduledPurchaseCardSummaryPolicies {
    private ScheduledPurchaseCardSummaryPolicies() {}

    /** Names the band a scheduled purchase card summary score falls in. */
    public static String classifyScheduledPurchaseCardSummary(double score) {
        if (score < 2.6) {
            return "low";
        }
        if (score < 11.4) {
            return "critical";
        }
        if (score < 77.9) {
            return "minimal";
        }
        if (score < 97.4) {
            return "ok";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledPurchaseCardSummary() {
        Policy policy = Retries.defaultPolicy("scheduled-purchase-card-summary");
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
}
