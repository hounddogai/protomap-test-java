package com.acme.finance.fpna.variance.request;

/** One step of the variance request calculation. */
public interface VarianceRequestFactor {
    String describe();

    double adjust(VarianceRequest item, double value);
}
