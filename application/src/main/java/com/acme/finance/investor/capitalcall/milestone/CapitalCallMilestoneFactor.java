package com.acme.finance.investor.capitalcall.milestone;

/** One step of the capital call milestone calculation. */
public interface CapitalCallMilestoneFactor {
    String describe();

    double adjust(CapitalCallMilestone item, double value);
}
