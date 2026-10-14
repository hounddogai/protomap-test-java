package com.acme.finance.credit.exposure.segment;

/** One step of the regional exposure manifest calculation. */
public interface RegionalExposureManifestAdjuster {
    String describe();

    double adjust(RegionalExposureManifest item, double value);
}
