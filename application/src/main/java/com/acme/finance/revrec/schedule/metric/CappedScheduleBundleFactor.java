package com.acme.finance.revrec.schedule.metric;

/** One step of the capped schedule bundle calculation. */
public interface CappedScheduleBundleFactor {
    String describe();

    double adjust(CappedScheduleBundle item, double value);
}
