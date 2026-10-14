package com.acme.finance.revrec.performanceobligation.obligationledger;

/** One step of the global performance obligation ledger calculation. */
public interface GlobalPerformanceObligationLedgerModifier {
    String describe();

    double adjust(GlobalPerformanceObligationLedger item, double value);
}
