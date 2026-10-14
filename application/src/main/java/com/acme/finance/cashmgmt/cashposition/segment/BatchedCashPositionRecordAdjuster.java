package com.acme.finance.cashmgmt.cashposition.segment;

/** One step of the batched cash position record calculation. */
public interface BatchedCashPositionRecordAdjuster {
    String describe();

    double adjust(BatchedCashPositionRecord item, double value);
}
