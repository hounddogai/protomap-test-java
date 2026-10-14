package com.acme.finance.cashmgmt.sweep.cycle;

/** One step of the tiered sweep cycle calculation. */
public interface TieredSweepCycleModifier {
    String describe();

    double adjust(TieredSweepCycle item, double value);
}
