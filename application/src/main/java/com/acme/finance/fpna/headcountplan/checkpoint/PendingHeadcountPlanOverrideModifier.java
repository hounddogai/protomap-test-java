package com.acme.finance.fpna.headcountplan.checkpoint;

/** One step of the pending headcount plan override calculation. */
public interface PendingHeadcountPlanOverrideModifier {
    String describe();

    double adjust(PendingHeadcountPlanOverride item, double value);
}
