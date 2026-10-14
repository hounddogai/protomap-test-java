package com.acme.finance.cashmgmt.cashposition.quota;

/** One step of the cash position ledger calculation. */
public interface CashPositionLedgerAdjuster {
    String describe();

    double adjust(CashPositionLedger item, double value);
}
