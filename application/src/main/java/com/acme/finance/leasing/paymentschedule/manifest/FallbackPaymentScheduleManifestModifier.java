package com.acme.finance.leasing.paymentschedule.manifest;

/** One step of the fallback payment schedule manifest calculation. */
public interface FallbackPaymentScheduleManifestModifier {
    String describe();

    double adjust(FallbackPaymentScheduleManifest item, double value);
}
