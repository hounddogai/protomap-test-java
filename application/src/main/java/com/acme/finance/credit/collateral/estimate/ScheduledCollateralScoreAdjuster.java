package com.acme.finance.credit.collateral.estimate;

/** One step of the scheduled collateral score calculation. */
public interface ScheduledCollateralScoreAdjuster {
    String describe();

    double adjust(ScheduledCollateralScore item, double value);
}
