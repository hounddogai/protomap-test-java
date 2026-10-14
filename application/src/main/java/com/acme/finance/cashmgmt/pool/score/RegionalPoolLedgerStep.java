package com.acme.finance.cashmgmt.pool.score;

/** One step of the regional pool ledger calculation. */
public interface RegionalPoolLedgerStep {
    String describe();

    double adjust(RegionalPoolLedger item, double value);
}
