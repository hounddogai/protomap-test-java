package com.acme.finance.cashmgmt.sweep.sweeppolicy;

/** One step of the adaptive sweep group calculation. */
public interface AdaptiveSweepGroupModifier {
    String describe();

    double adjust(AdaptiveSweepGroup item, double value);
}
