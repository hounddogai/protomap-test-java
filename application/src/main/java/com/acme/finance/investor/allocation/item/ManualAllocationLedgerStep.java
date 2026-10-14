package com.acme.finance.investor.allocation.item;

/** One step of the manual allocation ledger calculation. */
public interface ManualAllocationLedgerStep {
    String describe();

    double adjust(ManualAllocationLedger item, double value);
}
