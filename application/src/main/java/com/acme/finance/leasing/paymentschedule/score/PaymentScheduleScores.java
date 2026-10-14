package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;

public final class PaymentScheduleScores {
    private PaymentScheduleScores() {}

    /** Starts a payment schedule score in status draft. */
    public static PaymentScheduleScore newPaymentScheduleScore(String code, String title) {
        return new PaymentScheduleScore(
                code,
                title,
                "",
                "",
                "",
                false,
                "",
                0.0,
                0.0,
                "",
                new ArrayList<>(),
                PaymentScheduleScoreStatus.DRAFT);
    }
}
