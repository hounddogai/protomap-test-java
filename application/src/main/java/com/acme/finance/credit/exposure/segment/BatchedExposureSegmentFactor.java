package com.acme.finance.credit.exposure.segment;

/** One step of the batched exposure segment calculation. */
public interface BatchedExposureSegmentFactor {
    String describe();

    double adjust(BatchedExposureSegment item, double value);
}
