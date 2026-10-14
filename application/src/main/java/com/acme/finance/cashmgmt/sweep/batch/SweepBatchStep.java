package com.acme.finance.cashmgmt.sweep.batch;

/** One step of the sweep batch calculation. */
public interface SweepBatchStep {
    String describe();

    double adjust(SweepBatch item, double value);
}
