package com.acme.finance.credit.exposure.snapshot;

/** One step of the exposure snapshot calculation. */
public interface ExposureSnapshotStep {
    String describe();

    double adjust(ExposureSnapshot item, double value);
}
