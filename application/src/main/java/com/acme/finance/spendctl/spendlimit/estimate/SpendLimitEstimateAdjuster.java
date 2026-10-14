package com.acme.finance.spendctl.spendlimit.estimate;

/** One step of the spend limit estimate calculation. */
public interface SpendLimitEstimateAdjuster {
    String describe();

    double adjust(SpendLimitEstimate item, double value);
}
