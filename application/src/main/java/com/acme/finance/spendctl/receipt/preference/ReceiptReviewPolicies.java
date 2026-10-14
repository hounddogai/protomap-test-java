package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ReceiptReviewPolicies {
    private ReceiptReviewPolicies() {}

    /** Names the band a receipt review score falls in. */
    public static String classifyReceiptReview(double score) {
        if (score < 10.6) {
            return "elevated";
        }
        if (score < 41.9) {
            return "watch";
        }
        if (score < 57.6) {
            return "minimal";
        }
        return "critical";
    }

    public static String receiptReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReceiptReview() {
        Policy policy = Retries.defaultPolicy("receipt-review");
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

    public static double receiptReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.64;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
