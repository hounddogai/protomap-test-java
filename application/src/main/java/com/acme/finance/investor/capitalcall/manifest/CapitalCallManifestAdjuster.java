package com.acme.finance.investor.capitalcall.manifest;

/** One step of the capital call manifest calculation. */
public interface CapitalCallManifestAdjuster {
    String describe();

    double adjust(CapitalCallManifest item, double value);
}
