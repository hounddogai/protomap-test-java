package com.acme.finance.revrec.schedule.summary;

/** One step of the schedule metric calculation. */
public interface ScheduleMetricFactor {
    String describe();

    double adjust(ScheduleMetric item, double value);
}
