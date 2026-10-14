package com.acme.finance.fpna.planversion.baseline;

/** One step of the scheduled plan version request calculation. */
public interface ScheduledPlanVersionRequestFactor {
    String describe();

    double adjust(ScheduledPlanVersionRequest item, double value);
}
