package com.acme.finance.cashmgmt.sweep.proposal;

/** One step of the sweep adjustment calculation. */
public interface SweepAdjustmentAdjuster {
    String describe();

    double adjust(SweepAdjustment item, double value);
}
