package com.acme.finance.regreport.statutoryreturn.returnestimate;

/** One step of the rolling statutory return estimate calculation. */
public interface RollingStatutoryReturnEstimateAdjuster {
    String describe();

    double adjust(RollingStatutoryReturnEstimate item, double value);
}
