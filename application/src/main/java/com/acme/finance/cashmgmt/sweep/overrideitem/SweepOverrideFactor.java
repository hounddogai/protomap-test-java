package com.acme.finance.cashmgmt.sweep.overrideitem;

/** One step of the sweep override calculation. */
public interface SweepOverrideFactor {
    String describe();

    double adjust(SweepOverride item, double value);
}
