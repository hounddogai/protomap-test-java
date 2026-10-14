package com.acme.finance.cashmgmt.cashposition.request;

/** One step of the cash position target calculation. */
public interface CashPositionTargetStep {
    String describe();

    double adjust(CashPositionTarget item, double value);
}
