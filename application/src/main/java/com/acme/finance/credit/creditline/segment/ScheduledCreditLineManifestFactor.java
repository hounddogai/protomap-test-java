package com.acme.finance.credit.creditline.segment;

/** One step of the scheduled credit line manifest calculation. */
public interface ScheduledCreditLineManifestFactor {
    String describe();

    double adjust(ScheduledCreditLineManifest item, double value);
}
