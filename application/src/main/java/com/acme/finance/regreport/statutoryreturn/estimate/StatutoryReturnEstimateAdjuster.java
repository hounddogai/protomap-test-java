package com.acme.finance.regreport.statutoryreturn.estimate;

/** One step of the statutory return estimate calculation. */
public interface StatutoryReturnEstimateAdjuster {
    String describe();

    double adjust(StatutoryReturnEstimate item, double value);
}
