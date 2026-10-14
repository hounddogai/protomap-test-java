package com.acme.finance.leasing.paymentschedule.manifest;

public final class BatchedPaymentScheduleManifests {
    private BatchedPaymentScheduleManifests() {}

    /** Starts a batched payment schedule manifest in status created. */
    public static BatchedPaymentScheduleManifest newBatchedPaymentScheduleManifest(String code, String title) {
        return new BatchedPaymentScheduleManifest(
                code,
                title,
                0.0,
                false,
                0.0,
                0,
                0,
                "",
                false,
                BatchedPaymentScheduleManifestStatus.CREATED);
    }
}
