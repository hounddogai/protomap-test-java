package com.acme.finance.closeops.elimination.ledger;

public final class EliminationLedgers {
    private EliminationLedgers() {}

    /** Starts a elimination ledger in status requested. */
    public static EliminationLedger newEliminationLedger(String code, String title) {
        return new EliminationLedger(
                code,
                title,
                0.0,
                0.0,
                "",
                "",
                "",
                0.0,
                false,
                "",
                EliminationLedgerStatus.REQUESTED);
    }
}
