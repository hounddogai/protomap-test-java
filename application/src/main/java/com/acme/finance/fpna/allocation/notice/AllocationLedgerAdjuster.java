package com.acme.finance.fpna.allocation.notice;

/** One step of the allocation ledger calculation. */
public interface AllocationLedgerAdjuster {
    String describe();

    double adjust(AllocationLedger item, double value);
}
