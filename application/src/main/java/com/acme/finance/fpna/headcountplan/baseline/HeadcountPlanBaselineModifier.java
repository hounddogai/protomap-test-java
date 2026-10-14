package com.acme.finance.fpna.headcountplan.baseline;

/** One step of the headcount plan baseline calculation. */
public interface HeadcountPlanBaselineModifier {
    String describe();

    double adjust(HeadcountPlanBaseline item, double value);
}
