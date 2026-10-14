package com.acme.finance.leasing.paymentschedule.request;

/** One step of the payment schedule manifest calculation. */
public interface PaymentScheduleManifestModifier {
    String describe();

    double adjust(PaymentScheduleManifest item, double value);
}
