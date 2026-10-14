package com.acme.finance.leasing.paymentschedule.checkpoint;

public final class PaymentScheduleCheckpoints {
    private PaymentScheduleCheckpoints() {}

    /** Starts a payment schedule checkpoint in status open. */
    public static PaymentScheduleCheckpoint newPaymentScheduleCheckpoint(String code, String title) {
        return new PaymentScheduleCheckpoint(
                code,
                title,
                "",
                0,
                0,
                0,
                0,
                0.0,
                0,
                "",
                PaymentScheduleCheckpointStatus.OPEN);
    }
}
