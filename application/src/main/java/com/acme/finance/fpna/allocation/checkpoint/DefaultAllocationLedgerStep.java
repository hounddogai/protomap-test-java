package com.acme.finance.fpna.allocation.checkpoint;

/** One step of the default allocation ledger calculation. */
public interface DefaultAllocationLedgerStep {
    String describe();

    double adjust(DefaultAllocationLedger item, double value);
}
