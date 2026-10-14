package com.acme.finance.cashmgmt.sweep.proposal;

/** One step of the fallback sweep ledger calculation. */
public interface FallbackSweepLedgerModifier {
    String describe();

    double adjust(FallbackSweepLedger item, double value);
}
