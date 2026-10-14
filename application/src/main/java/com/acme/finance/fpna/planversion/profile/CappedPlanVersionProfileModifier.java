package com.acme.finance.fpna.planversion.profile;

/** One step of the capped plan version profile calculation. */
public interface CappedPlanVersionProfileModifier {
    String describe();

    double adjust(CappedPlanVersionProfile item, double value);
}
