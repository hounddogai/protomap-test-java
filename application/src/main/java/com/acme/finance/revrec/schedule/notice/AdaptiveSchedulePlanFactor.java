package com.acme.finance.revrec.schedule.notice;

/** One step of the adaptive schedule plan calculation. */
public interface AdaptiveSchedulePlanFactor {
    String describe();

    double adjust(AdaptiveSchedulePlan item, double value);
}
