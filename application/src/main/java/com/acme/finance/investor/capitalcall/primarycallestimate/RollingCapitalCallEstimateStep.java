package com.acme.finance.investor.capitalcall.primarycallestimate;

/** One step of the rolling capital call estimate calculation. */
public interface RollingCapitalCallEstimateStep {
    String describe();

    double adjust(RollingCapitalCallEstimate item, double value);
}
