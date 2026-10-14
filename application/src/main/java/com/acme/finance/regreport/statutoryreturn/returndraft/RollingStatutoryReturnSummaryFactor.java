package com.acme.finance.regreport.statutoryreturn.returndraft;

/** One step of the rolling statutory return summary calculation. */
public interface RollingStatutoryReturnSummaryFactor {
    String describe();

    double adjust(RollingStatutoryReturnSummary item, double value);
}
