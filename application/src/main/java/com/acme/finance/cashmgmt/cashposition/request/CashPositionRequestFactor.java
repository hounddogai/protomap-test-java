package com.acme.finance.cashmgmt.cashposition.request;

/** One step of the cash position request calculation. */
public interface CashPositionRequestFactor {
    String describe();

    double adjust(CashPositionRequest item, double value);
}
