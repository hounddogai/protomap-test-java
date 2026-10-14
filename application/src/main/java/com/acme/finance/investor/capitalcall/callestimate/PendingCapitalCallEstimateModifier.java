package com.acme.finance.investor.capitalcall.callestimate;

/** One step of the pending capital call estimate calculation. */
public interface PendingCapitalCallEstimateModifier {
    String describe();

    double adjust(PendingCapitalCallEstimate item, double value);
}
