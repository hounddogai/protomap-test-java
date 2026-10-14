package com.acme.finance.investor.capitalcall.primarycallestimate;

/** One step of the fallback capital call assignment calculation. */
public interface FallbackCapitalCallAssignmentAdjuster {
    String describe();

    double adjust(FallbackCapitalCallAssignment item, double value);
}
