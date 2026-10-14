package com.acme.finance.fpna.headcountplan.recorditem;

/** One step of the headcount plan variance calculation. */
public interface HeadcountPlanVarianceModifier {
    String describe();

    double adjust(HeadcountPlanVariance item, double value);
}
