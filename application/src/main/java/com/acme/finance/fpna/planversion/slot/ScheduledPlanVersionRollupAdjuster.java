package com.acme.finance.fpna.planversion.slot;

/** One step of the scheduled plan version rollup calculation. */
public interface ScheduledPlanVersionRollupAdjuster {
    String describe();

    double adjust(ScheduledPlanVersionRollup item, double value);
}
