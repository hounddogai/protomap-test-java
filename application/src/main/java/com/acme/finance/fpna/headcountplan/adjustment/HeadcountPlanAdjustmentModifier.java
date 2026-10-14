package com.acme.finance.fpna.headcountplan.adjustment;

/** One step of the headcount plan adjustment calculation. */
public interface HeadcountPlanAdjustmentModifier {
    String describe();

    double adjust(HeadcountPlanAdjustment item, double value);
}
