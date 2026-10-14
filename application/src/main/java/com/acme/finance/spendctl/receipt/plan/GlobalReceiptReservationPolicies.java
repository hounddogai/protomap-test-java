package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalReceiptReservationPolicies {
    private GlobalReceiptReservationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalReceiptReservation() {
        Policy policy = Retries.defaultPolicy("global-receipt-reservation");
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

    /** Names the band a global receipt reservation score falls in. */
    public static String classifyGlobalReceiptReservation(double score) {
        if (score < 51.7) {
            return "minimal";
        }
        if (score < 60.7) {
            return "ok";
        }
        if (score < 72.7) {
            return "watch";
        }
        return "medium";
    }

    public static int globalReceiptReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static String globalReceiptReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
