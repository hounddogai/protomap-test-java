package com.acme.finance.investor.capitalcall.estimate;

/** One step of the capital call cycle calculation. */
public interface CapitalCallCycleAdjuster {
    String describe();

    double adjust(CapitalCallCycle item, double value);
}
