package com.acme.finance.credit.covenant.target;

public final class CovenantLedgers {
    private CovenantLedgers() {}

    /** Starts a covenant ledger in status idle. */
    public static CovenantLedger newCovenantLedger(String code, String name) {
        return new CovenantLedger(code, name, "", "", 0.0, "", 0, 0, 0.0, 0.0, CovenantLedgerStatus.IDLE);
    }
}
