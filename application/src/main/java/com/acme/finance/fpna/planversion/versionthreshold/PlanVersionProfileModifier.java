package com.acme.finance.fpna.planversion.versionthreshold;

/** One step of the plan version profile calculation. */
public interface PlanVersionProfileModifier {
    String describe();

    double adjust(PlanVersionProfile item, double value);
}
