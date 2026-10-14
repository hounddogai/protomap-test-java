package com.acme.finance.revrec.deferral.schedule;

/** One step of the global deferral batch calculation. */
public interface GlobalDeferralBatchAdjuster {
    String describe();

    double adjust(GlobalDeferralBatch item, double value);
}
