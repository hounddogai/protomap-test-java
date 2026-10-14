package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** One step of the batched sweep notice calculation. */
public interface BatchedSweepNoticeAdjuster {
    String describe();

    double adjust(BatchedSweepNotice item, double value);
}
