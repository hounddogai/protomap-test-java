package com.acme.finance.cashmgmt.cashposition.positiontemplate;

/** One step of the cash position record calculation. */
public interface CashPositionRecordAdjuster {
    String describe();

    double adjust(CashPositionRecord item, double value);
}
