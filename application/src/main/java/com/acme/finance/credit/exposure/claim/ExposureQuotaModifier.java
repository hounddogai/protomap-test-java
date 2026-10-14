package com.acme.finance.credit.exposure.claim;

/** One step of the exposure quota calculation. */
public interface ExposureQuotaModifier {
    String describe();

    double adjust(ExposureQuota item, double value);
}
