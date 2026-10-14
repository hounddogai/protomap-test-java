package com.acme.finance.credit.exposure.variance;

/** One step of the capped exposure record calculation. */
public interface CappedExposureRecordStep {
    String describe();

    double adjust(CappedExposureRecord item, double value);
}
