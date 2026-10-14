package com.acme.finance.leasing.paymentschedule.manifest;

/** One step of the batched payment schedule manifest calculation. */
public interface BatchedPaymentScheduleManifestStep {
    String describe();

    double adjust(BatchedPaymentScheduleManifest item, double value);
}
