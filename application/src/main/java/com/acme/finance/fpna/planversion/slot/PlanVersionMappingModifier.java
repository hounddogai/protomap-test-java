package com.acme.finance.fpna.planversion.slot;

/** One step of the plan version mapping calculation. */
public interface PlanVersionMappingModifier {
    String describe();

    double adjust(PlanVersionMapping item, double value);
}
