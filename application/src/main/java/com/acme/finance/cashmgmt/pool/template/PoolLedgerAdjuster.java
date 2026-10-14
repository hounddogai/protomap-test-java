package com.acme.finance.cashmgmt.pool.template;

/** One step of the pool ledger calculation. */
public interface PoolLedgerAdjuster {
    String describe();

    double adjust(PoolLedger item, double value);
}
