package com.acme.finance.cashmgmt.sweep.target;

/** One step of the sweep target calculation. */
public interface SweepTargetModifier {
    String describe();

    double adjust(SweepTarget item, double value);
}
