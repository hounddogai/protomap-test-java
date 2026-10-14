package com.acme.finance.credit.exposure.exposuresnapshot;

/** One step of the regional exposure snapshot calculation. */
public interface RegionalExposureSnapshotFactor {
    String describe();

    double adjust(RegionalExposureSnapshot item, double value);
}
