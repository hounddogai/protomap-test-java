package com.acme.finance.leasing.paymentschedule.checkpoint;

public final class PaymentScheduleBundles {
    private PaymentScheduleBundles() {}

    /** Starts a payment schedule bundle in status idle. */
    public static PaymentScheduleBundle newPaymentScheduleBundle(String code, String name) {
        return new PaymentScheduleBundle(code, name, 0.0, 0.0, 0.0, false, 0, 0, 0, PaymentScheduleBundleStatus.IDLE);
    }
}
