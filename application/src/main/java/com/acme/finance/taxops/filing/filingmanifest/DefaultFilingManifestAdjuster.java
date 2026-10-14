package com.acme.finance.taxops.filing.filingmanifest;

/** One step of the default filing manifest calculation. */
public interface DefaultFilingManifestAdjuster {
    String describe();

    double adjust(DefaultFilingManifest item, double value);
}
