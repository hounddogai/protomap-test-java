package com.acme.finance.leasing.paymentschedule.request;

public final class PaymentScheduleManifests {
    private PaymentScheduleManifests() {}

    /** Starts a payment schedule manifest in status open. */
    public static PaymentScheduleManifest newPaymentScheduleManifest(String code, String label) {
        return new PaymentScheduleManifest(
                code,
                label,
                0.0,
                0,
                "",
                "",
                0,
                "",
                "",
                0,
                "",
                PaymentScheduleManifestStatus.OPEN);
    }
}
