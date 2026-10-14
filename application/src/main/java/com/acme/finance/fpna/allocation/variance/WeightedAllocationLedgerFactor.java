package com.acme.finance.fpna.allocation.variance;

/** One step of the weighted allocation ledger calculation. */
public interface WeightedAllocationLedgerFactor {
    String describe();

    double adjust(WeightedAllocationLedger item, double value);
}
