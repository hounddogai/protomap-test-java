package com.acme.finance.fpna.planversion.baseline;

/** One step of the capped plan version variance calculation. */
public interface CappedPlanVersionVarianceModifier {
    String describe();

    double adjust(CappedPlanVersionVariance item, double value);
}
