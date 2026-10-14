package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;

public final class PaymentScheduleOverrides {
    private PaymentScheduleOverrides() {}

    /** Starts a payment schedule override in status new. */
    public static PaymentScheduleOverride newPaymentScheduleOverride(String code, String title) {
        return new PaymentScheduleOverride(
                code,
                title,
                0,
                0,
                0,
                new ArrayList<>(),
                "",
                PaymentScheduleOverrideStatus.NEW);
    }
}
