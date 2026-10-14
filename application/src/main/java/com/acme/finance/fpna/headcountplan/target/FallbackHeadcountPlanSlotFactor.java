package com.acme.finance.fpna.headcountplan.target;

/** One step of the fallback headcount plan slot calculation. */
public interface FallbackHeadcountPlanSlotFactor {
    String describe();

    double adjust(FallbackHeadcountPlanSlot item, double value);
}
