package com.acme.finance.cashmgmt.cashposition.segment;

/** One step of the cash position baseline calculation. */
public interface CashPositionBaselineFactor {
    String describe();

    double adjust(CashPositionBaseline item, double value);
}
