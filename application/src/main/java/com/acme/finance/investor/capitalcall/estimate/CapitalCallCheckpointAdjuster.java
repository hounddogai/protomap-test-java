package com.acme.finance.investor.capitalcall.estimate;

/** One step of the capital call checkpoint calculation. */
public interface CapitalCallCheckpointAdjuster {
    String describe();

    double adjust(CapitalCallCheckpoint item, double value);
}
