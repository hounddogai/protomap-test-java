package com.acme.finance.cashmgmt.cashposition.checkpoint;

/** One step of the cash position window calculation. */
public interface CashPositionWindowModifier {
    String describe();

    double adjust(CashPositionWindow item, double value);
}
