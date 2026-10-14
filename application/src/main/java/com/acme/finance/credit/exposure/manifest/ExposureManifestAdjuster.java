package com.acme.finance.credit.exposure.manifest;

/** One step of the exposure manifest calculation. */
public interface ExposureManifestAdjuster {
    String describe();

    double adjust(ExposureManifest item, double value);
}
