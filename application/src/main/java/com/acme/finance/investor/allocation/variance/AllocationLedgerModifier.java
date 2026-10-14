package com.acme.finance.investor.allocation.variance;

/** One step of the allocation ledger calculation. */
public interface AllocationLedgerModifier {
    String describe();

    double adjust(AllocationLedger item, double value);
}
