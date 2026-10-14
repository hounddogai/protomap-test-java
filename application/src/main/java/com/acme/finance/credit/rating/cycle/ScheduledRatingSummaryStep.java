package com.acme.finance.credit.rating.cycle;

/** One step of the scheduled rating summary calculation. */
public interface ScheduledRatingSummaryStep {
    String describe();

    double adjust(ScheduledRatingSummary item, double value);
}
