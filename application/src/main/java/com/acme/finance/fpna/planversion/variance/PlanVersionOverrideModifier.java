package com.acme.finance.fpna.planversion.variance;

/** One step of the plan version override calculation. */
public interface PlanVersionOverrideModifier {
    String describe();

    double adjust(PlanVersionOverride item, double value);
}
