package com.acme.finance.cashmgmt.cashposition.positiondraft;

/** One step of the cash position mapping calculation. */
public interface CashPositionMappingAdjuster {
    String describe();

    double adjust(CashPositionMapping item, double value);
}
