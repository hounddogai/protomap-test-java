package com.acme.finance.investor.distribution.slot;

/** One step of the distribution schedule calculation. */
public interface DistributionScheduleAdjuster {
    String describe();

    double adjust(DistributionSchedule item, double value);
}
