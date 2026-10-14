package com.acme.finance.cashmgmt.sweep.profile;

/** One step of the sweep cycle calculation. */
public interface SweepCycleModifier {
    String describe();

    double adjust(SweepCycle item, double value);
}
