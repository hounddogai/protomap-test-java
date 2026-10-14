package com.acme.finance.credit.exposure.snapshot;

/** One step of the exposure segment calculation. */
public interface ExposureSegmentStep {
    String describe();

    double adjust(ExposureSegment item, double value);
}
