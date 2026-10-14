package com.acme.finance.investor.capitalcall.ledger;

public final class LenientCapitalCallLedgers {
    private LenientCapitalCallLedgers() {}

    /** Starts a lenient capital call ledger in status proposed. */
    public static LenientCapitalCallLedger newLenientCapitalCallLedger(String code, String name) {
        return new LenientCapitalCallLedger(
                code,
                name,
                false,
                "",
                "",
                "",
                0.0,
                LenientCapitalCallLedgerStatus.PROPOSED);
    }
}
