package com.acme.finance.fpna.planversion.slot;

/** One step of the lenient plan version adjustment calculation. */
public interface LenientPlanVersionAdjustmentModifier {
    String describe();

    double adjust(LenientPlanVersionAdjustment item, double value);
}
