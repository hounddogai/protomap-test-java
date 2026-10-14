package com.acme.finance.fpna.planversion.threshold;

/** One step of the plan version notice calculation. */
public interface PlanVersionNoticeFactor {
    String describe();

    double adjust(PlanVersionNotice item, double value);
}
