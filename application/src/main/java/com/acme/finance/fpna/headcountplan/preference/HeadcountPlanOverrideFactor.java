package com.acme.finance.fpna.headcountplan.preference;

/** One step of the headcount plan override calculation. */
public interface HeadcountPlanOverrideFactor {
    String describe();

    double adjust(HeadcountPlanOverride item, double value);
}
