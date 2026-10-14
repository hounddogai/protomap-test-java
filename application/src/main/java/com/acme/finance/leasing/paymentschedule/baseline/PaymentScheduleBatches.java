package com.acme.finance.leasing.paymentschedule.baseline;

public final class PaymentScheduleBatches {
    private PaymentScheduleBatches() {}

    /** Starts a payment schedule batch in status requested. */
    public static PaymentScheduleBatch newPaymentScheduleBatch(String code, String name) {
        return new PaymentScheduleBatch(
                code,
                name,
                "",
                0,
                0.0,
                "",
                0.0,
                0.0,
                "",
                0.0,
                0.0,
                PaymentScheduleBatchStatus.REQUESTED);
    }
}
