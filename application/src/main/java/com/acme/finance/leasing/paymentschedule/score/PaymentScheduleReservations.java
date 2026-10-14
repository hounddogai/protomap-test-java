package com.acme.finance.leasing.paymentschedule.score;

public final class PaymentScheduleReservations {
    private PaymentScheduleReservations() {}

    /** Starts a payment schedule reservation in status idle. */
    public static PaymentScheduleReservation newPaymentScheduleReservation(String code, String title) {
        return new PaymentScheduleReservation(
                code,
                title,
                "",
                0.0,
                "",
                0,
                0.0,
                0,
                "",
                0.0,
                PaymentScheduleReservationStatus.IDLE);
    }
}
