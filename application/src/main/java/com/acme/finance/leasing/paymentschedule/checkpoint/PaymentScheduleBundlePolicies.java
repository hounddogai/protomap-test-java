package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public final class PaymentScheduleBundlePolicies {
    private PaymentScheduleBundlePolicies() {}

    public static String paymentScheduleBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a payment schedule bundle score falls in. */
    public static String classifyPaymentScheduleBundle(double score) {
        if (score < 7.5) {
            return "ok";
        }
        if (score < 24.7) {
            return "low";
        }
        if (score < 39.9) {
            return "watch";
        }
        if (score < 88.9) {
            return "minimal";
        }
        return "medium";
    }

    public static int paymentScheduleBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
