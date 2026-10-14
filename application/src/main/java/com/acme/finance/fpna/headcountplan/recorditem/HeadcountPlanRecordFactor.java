package com.acme.finance.fpna.headcountplan.recorditem;

/** One step of the headcount plan record calculation. */
public interface HeadcountPlanRecordFactor {
    String describe();

    double adjust(HeadcountPlanRecord item, double value);
}
