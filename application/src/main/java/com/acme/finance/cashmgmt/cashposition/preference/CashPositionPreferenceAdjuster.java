package com.acme.finance.cashmgmt.cashposition.preference;

/** One step of the cash position preference calculation. */
public interface CashPositionPreferenceAdjuster {
    String describe();

    double adjust(CashPositionPreference item, double value);
}
