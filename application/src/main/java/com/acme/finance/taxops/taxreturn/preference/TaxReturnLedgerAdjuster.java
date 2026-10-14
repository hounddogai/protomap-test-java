package com.acme.finance.taxops.taxreturn.preference;

/** One step of the tax return ledger calculation. */
public interface TaxReturnLedgerAdjuster {
    String describe();

    double adjust(TaxReturnLedger item, double value);
}
