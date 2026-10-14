package com.acme.finance.credit.exposure.segment;

/** One step of the batched exposure bundle calculation. */
public interface BatchedExposureBundleAdjuster {
    String describe();

    double adjust(BatchedExposureBundle item, double value);
}
