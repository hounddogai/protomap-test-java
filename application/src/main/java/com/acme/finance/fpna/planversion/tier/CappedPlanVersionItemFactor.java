package com.acme.finance.fpna.planversion.tier;

/** One step of the capped plan version item calculation. */
public interface CappedPlanVersionItemFactor {
    String describe();

    double adjust(CappedPlanVersionItem item, double value);
}
