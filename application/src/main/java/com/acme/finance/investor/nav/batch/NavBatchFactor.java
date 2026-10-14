package com.acme.finance.investor.nav.batch;

/** One step of the nav batch calculation. */
public interface NavBatchFactor {
    String describe();

    double adjust(NavBatch item, double value);
}
