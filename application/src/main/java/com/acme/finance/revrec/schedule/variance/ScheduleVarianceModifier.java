package com.acme.finance.revrec.schedule.variance;

/** One step of the schedule variance calculation. */
public interface ScheduleVarianceModifier {
    String describe();

    double adjust(ScheduleVariance item, double value);
}
