package com.acme.finance.revrec.schedule.summary;

/** One step of the schedule summary calculation. */
public interface ScheduleSummaryModifier {
    String describe();

    double adjust(ScheduleSummary item, double value);
}
