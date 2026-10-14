package com.acme.finance.cashmgmt.cashposition.request;

/** One step of the cash position profile calculation. */
public interface CashPositionProfileFactor {
    String describe();

    double adjust(CashPositionProfile item, double value);
}
