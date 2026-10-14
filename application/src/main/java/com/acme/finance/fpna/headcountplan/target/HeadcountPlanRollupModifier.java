package com.acme.finance.fpna.headcountplan.target;

/** One step of the headcount plan rollup calculation. */
public interface HeadcountPlanRollupModifier {
    String describe();

    double adjust(HeadcountPlanRollup item, double value);
}
