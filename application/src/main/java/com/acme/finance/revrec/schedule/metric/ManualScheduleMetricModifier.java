package com.acme.finance.revrec.schedule.metric;

/** One step of the manual schedule metric calculation. */
public interface ManualScheduleMetricModifier {
    String describe();

    double adjust(ManualScheduleMetric item, double value);
}
