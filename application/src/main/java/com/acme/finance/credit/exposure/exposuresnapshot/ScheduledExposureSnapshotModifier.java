package com.acme.finance.credit.exposure.exposuresnapshot;

/** One step of the scheduled exposure snapshot calculation. */
public interface ScheduledExposureSnapshotModifier {
    String describe();

    double adjust(ScheduledExposureSnapshot item, double value);
}
