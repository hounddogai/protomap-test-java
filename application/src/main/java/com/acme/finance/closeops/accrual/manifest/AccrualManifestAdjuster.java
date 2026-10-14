package com.acme.finance.closeops.accrual.manifest;

/** One step of the accrual manifest calculation. */
public interface AccrualManifestAdjuster {
    String describe();

    double adjust(AccrualManifest item, double value);
}
