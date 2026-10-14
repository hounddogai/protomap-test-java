package com.acme.finance.closeops.periodclose.estimate;

/** One step of the period close estimate calculation. */
public interface PeriodCloseEstimateFactor {
    String describe();

    double adjust(PeriodCloseEstimate item, double value);
}
