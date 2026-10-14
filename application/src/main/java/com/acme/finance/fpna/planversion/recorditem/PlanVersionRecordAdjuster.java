package com.acme.finance.fpna.planversion.recorditem;

/** One step of the plan version record calculation. */
public interface PlanVersionRecordAdjuster {
    String describe();

    double adjust(PlanVersionRecord item, double value);
}
