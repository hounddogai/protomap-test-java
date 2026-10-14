package com.acme.finance.leasing.paymentschedule.rollup;

import java.util.Locale;

public final class PaymentScheduleReviewPolicies {
    private PaymentScheduleReviewPolicies() {}

    /** Puts a payment schedule review code in its canonical PSR- form. */
    public static String normalizePaymentScheduleReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSR-")) {
            return clean;
        }
        return String.format("PSR-%s", clean.replace(" ", "-"));
    }

    public static int paymentScheduleReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a payment schedule review score falls in. */
    public static String classifyPaymentScheduleReview(double score) {
        if (score < 28.3) {
            return "ok";
        }
        if (score < 60.0) {
            return "low";
        }
        if (score < 81.5) {
            return "watch";
        }
        return "critical";
    }
}
