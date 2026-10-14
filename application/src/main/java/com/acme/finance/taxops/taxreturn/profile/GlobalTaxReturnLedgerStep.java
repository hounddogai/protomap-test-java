package com.acme.finance.taxops.taxreturn.profile;

/** One step of the global tax return ledger calculation. */
public interface GlobalTaxReturnLedgerStep {
    String describe();

    double adjust(GlobalTaxReturnLedger item, double value);
}
