package com.acme.finance.taxops.withholding.reservation;

/** One step of the seasonal withholding milestone calculation. */
public interface SeasonalWithholdingMilestoneStep {
    String describe();

    double adjust(SeasonalWithholdingMilestone item, double value);
}
