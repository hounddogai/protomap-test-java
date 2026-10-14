package com.acme.finance.fpna.headcountplan.batch;

/** One step of the headcount plan estimate calculation. */
public interface HeadcountPlanEstimateModifier {
    String describe();

    double adjust(HeadcountPlanEstimate item, double value);
}
