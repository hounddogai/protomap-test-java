package com.acme.finance.investor.capitalcall.window;

/** One step of the capital call threshold calculation. */
public interface CapitalCallThresholdAdjuster {
    String describe();

    double adjust(CapitalCallThreshold item, double value);
}
