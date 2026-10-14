package com.acme.finance.revrec.schedule.rule;

/** One step of the capped schedule summary calculation. */
public interface CappedScheduleSummaryStep {
    String describe();

    double adjust(CappedScheduleSummary item, double value);
}
