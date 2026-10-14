package com.acme.finance.fpna.variance.draft;

/** One step of the variance draft calculation. */
public interface VarianceDraftFactor {
    String describe();

    double adjust(VarianceDraft item, double value);
}
