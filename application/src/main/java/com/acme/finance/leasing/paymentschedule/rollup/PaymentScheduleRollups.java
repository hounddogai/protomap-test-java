package com.acme.finance.leasing.paymentschedule.rollup;

public final class PaymentScheduleRollups {
    private PaymentScheduleRollups() {}

    /** Starts a payment schedule rollup in status planned. */
    public static PaymentScheduleRollup newPaymentScheduleRollup(String code, String title) {
        return new PaymentScheduleRollup(
                code,
                title,
                0.0,
                0.0,
                "",
                0.0,
                0,
                0.0,
                0.0,
                PaymentScheduleRollupStatus.PLANNED);
    }
}
