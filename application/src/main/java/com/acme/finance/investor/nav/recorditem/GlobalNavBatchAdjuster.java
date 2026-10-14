package com.acme.finance.investor.nav.recorditem;

/** One step of the global nav batch calculation. */
public interface GlobalNavBatchAdjuster {
    String describe();

    double adjust(GlobalNavBatch item, double value);
}
