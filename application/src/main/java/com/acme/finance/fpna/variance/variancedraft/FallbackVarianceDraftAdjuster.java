package com.acme.finance.fpna.variance.variancedraft;

/** One step of the fallback variance draft calculation. */
public interface FallbackVarianceDraftAdjuster {
    String describe();

    double adjust(FallbackVarianceDraft item, double value);
}
