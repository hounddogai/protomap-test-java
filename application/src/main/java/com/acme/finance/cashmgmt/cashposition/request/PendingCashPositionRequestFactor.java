package com.acme.finance.cashmgmt.cashposition.request;

/** One step of the pending cash position request calculation. */
public interface PendingCashPositionRequestFactor {
    String describe();

    double adjust(PendingCashPositionRequest item, double value);
}
