package com.acme.finance.cashmgmt.cashposition.forecast;

/** One step of the cash position tier calculation. */
public interface CashPositionTierFactor {
    String describe();

    double adjust(CashPositionTier item, double value);
}
