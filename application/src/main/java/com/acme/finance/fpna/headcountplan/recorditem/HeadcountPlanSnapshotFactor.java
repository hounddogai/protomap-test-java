package com.acme.finance.fpna.headcountplan.recorditem;

/** One step of the headcount plan snapshot calculation. */
public interface HeadcountPlanSnapshotFactor {
    String describe();

    double adjust(HeadcountPlanSnapshot item, double value);
}
