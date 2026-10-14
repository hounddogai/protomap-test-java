package com.acme.finance.fpna.planversion.baseline;

/** One step of the plan version group calculation. */
public interface PlanVersionGroupFactor {
    String describe();

    double adjust(PlanVersionGroup item, double value);
}
