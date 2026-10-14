package com.acme.finance.closeops.elimination.eliminationledger;

/** One step of the seasonal elimination ledger calculation. */
public interface SeasonalEliminationLedgerFactor {
    String describe();

    double adjust(SeasonalEliminationLedger item, double value);
}
