package com.acme.finance.cashmgmt.sweep.cycle;

/** One step of the sweep exception calculation. */
public interface SweepExceptionAdjuster {
    String describe();

    double adjust(SweepException item, double value);
}
