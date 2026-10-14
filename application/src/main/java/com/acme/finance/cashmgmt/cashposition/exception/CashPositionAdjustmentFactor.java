package com.acme.finance.cashmgmt.cashposition.exception;

/** One step of the cash position adjustment calculation. */
public interface CashPositionAdjustmentFactor {
    String describe();

    double adjust(CashPositionAdjustment item, double value);
}
