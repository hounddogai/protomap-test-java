package com.acme.finance.leasing.paymentschedule.score;

public final class PaymentScheduleReservationPolicies {
    private PaymentScheduleReservationPolicies() {}

    public static int paymentScheduleReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a payment schedule reservation score falls in. */
    public static String classifyPaymentScheduleReservation(double score) {
        if (score < 1.8) {
            return "elevated";
        }
        if (score < 12.5) {
            return "low";
        }
        if (score < 23.8) {
            return "watch";
        }
        if (score < 65.2) {
            return "medium";
        }
        return "ok";
    }
}
