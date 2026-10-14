package com.acme.finance.fpna.headcountplan.recorditem;

/** One step of the headcount plan slot calculation. */
public interface HeadcountPlanSlotStep {
    String describe();

    double adjust(HeadcountPlanSlot item, double value);
}
