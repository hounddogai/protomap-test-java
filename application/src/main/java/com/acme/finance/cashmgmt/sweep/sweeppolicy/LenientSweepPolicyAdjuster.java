package com.acme.finance.cashmgmt.sweep.sweeppolicy;

/** One step of the lenient sweep policy calculation. */
public interface LenientSweepPolicyAdjuster {
    String describe();

    double adjust(LenientSweepPolicy item, double value);
}
