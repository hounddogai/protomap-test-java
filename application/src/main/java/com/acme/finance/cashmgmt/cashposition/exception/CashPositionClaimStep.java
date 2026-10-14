package com.acme.finance.cashmgmt.cashposition.exception;

/** One step of the cash position claim calculation. */
public interface CashPositionClaimStep {
    String describe();

    double adjust(CashPositionClaim item, double value);
}
