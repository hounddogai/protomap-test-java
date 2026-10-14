package com.acme.finance.cashmgmt.pool.ledger;

/** One step of the fallback pool ledger calculation. */
public interface FallbackPoolLedgerAdjuster {
    String describe();

    double adjust(FallbackPoolLedger item, double value);
}
