package com.acme.finance.fpna.variance.variancemanifest;

/** One step of the variance schedule calculation. */
public interface VarianceScheduleStep {
    String describe();

    double adjust(VarianceSchedule item, double value);
}
