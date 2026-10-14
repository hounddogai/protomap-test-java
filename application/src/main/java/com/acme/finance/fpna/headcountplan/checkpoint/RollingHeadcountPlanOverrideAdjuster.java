package com.acme.finance.fpna.headcountplan.checkpoint;

/** One step of the rolling headcount plan override calculation. */
public interface RollingHeadcountPlanOverrideAdjuster {
    String describe();

    double adjust(RollingHeadcountPlanOverride item, double value);
}
