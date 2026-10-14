package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** One step of the strict sweep cycle calculation. */
public interface StrictSweepCycleStep {
    String describe();

    double adjust(StrictSweepCycle item, double value);
}
