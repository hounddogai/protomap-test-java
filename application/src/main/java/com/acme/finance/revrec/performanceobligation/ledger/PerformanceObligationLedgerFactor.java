package com.acme.finance.revrec.performanceobligation.ledger;

/** One step of the performance obligation ledger calculation. */
public interface PerformanceObligationLedgerFactor {
    String describe();

    double adjust(PerformanceObligationLedger item, double value);
}
