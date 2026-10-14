package com.acme.finance.fpna.variance.cycle;

/** One step of the variance ledger calculation. */
public interface VarianceLedgerAdjuster {
    String describe();

    double adjust(VarianceLedger item, double value);
}
