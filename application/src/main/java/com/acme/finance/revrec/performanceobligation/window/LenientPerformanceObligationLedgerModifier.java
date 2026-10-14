package com.acme.finance.revrec.performanceobligation.window;

/** One step of the lenient performance obligation ledger calculation. */
public interface LenientPerformanceObligationLedgerModifier {
    String describe();

    double adjust(LenientPerformanceObligationLedger item, double value);
}
