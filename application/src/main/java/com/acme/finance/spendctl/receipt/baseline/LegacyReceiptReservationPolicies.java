package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LegacyReceiptReservationPolicies {
    private LegacyReceiptReservationPolicies() {}

    /** Names the band a legacy receipt reservation score falls in. */
    public static String classifyLegacyReceiptReservation(double score) {
        if (score < 18.2) {
            return "high";
        }
        if (score < 43.3) {
            return "medium";
        }
        if (score < 44.3) {
            return "ok";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyReceiptReservation() {
        Policy policy = Retries.defaultPolicy("legacy-receipt-reservation");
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
