package com.acme.finance.closeops.elimination.slot;

/** One step of the strict elimination target calculation. */
public interface StrictEliminationTargetAdjuster {
    String describe();

    double adjust(StrictEliminationTarget item, double value);
}
