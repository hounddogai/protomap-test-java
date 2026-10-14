package com.acme.finance.cashmgmt.cashposition.template;

/** One step of the cash position entry calculation. */
public interface CashPositionEntryFactor {
    String describe();

    double adjust(CashPositionEntry item, double value);
}
