package com.acme.finance.closeops.elimination.eliminationledger;

public final class SeasonalEliminationLedgers {
    private SeasonalEliminationLedgers() {}

    /** Starts a seasonal elimination ledger in status draft. */
    public static SeasonalEliminationLedger newSeasonalEliminationLedger(String code, String name) {
        return new SeasonalEliminationLedger(code, name, 0.0, "", 0, "", "", SeasonalEliminationLedgerStatus.DRAFT);
    }
}
