package com.acme.finance.closeops.accrual.ledger;

/** One step of the accrual ledger calculation. */
public interface AccrualLedgerStep {
    String describe();

    double adjust(AccrualLedger item, double value);
}
