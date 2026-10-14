package com.acme.finance.fpna.planversion.variance;

/** One step of the fallback plan version variance calculation. */
public interface FallbackPlanVersionVarianceFactor {
    String describe();

    double adjust(FallbackPlanVersionVariance item, double value);
}
