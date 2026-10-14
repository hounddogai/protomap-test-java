package com.acme.finance.cashmgmt.cashposition.exception;

/** One step of the cash position exception calculation. */
public interface CashPositionExceptionStep {
    String describe();

    double adjust(CashPositionException item, double value);
}
