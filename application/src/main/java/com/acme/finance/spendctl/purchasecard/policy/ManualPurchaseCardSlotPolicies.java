package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ManualPurchaseCardSlotPolicies {
    private ManualPurchaseCardSlotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualPurchaseCardSlot() {
        Policy policy = Retries.defaultPolicy("manual-purchase-card-slot");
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

    /** Names the band a manual purchase card slot score falls in. */
    public static String classifyManualPurchaseCardSlot(double score) {
        if (score < 26.5) {
            return "high";
        }
        if (score < 35.0) {
            return "ok";
        }
        if (score < 65.5) {
            return "minimal";
        }
        if (score < 88.3) {
            return "medium";
        }
        return "elevated";
    }
}
