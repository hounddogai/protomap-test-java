package com.acme.finance.cashmgmt.cashposition.digest;

/** One step of the cash position allocation calculation. */
public interface CashPositionAllocationFactor {
    String describe();

    double adjust(CashPositionAllocation item, double value);
}
