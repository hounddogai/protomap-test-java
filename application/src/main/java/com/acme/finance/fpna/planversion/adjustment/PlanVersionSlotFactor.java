package com.acme.finance.fpna.planversion.adjustment;

/** One step of the plan version slot calculation. */
public interface PlanVersionSlotFactor {
    String describe();

    double adjust(PlanVersionSlot item, double value);
}
