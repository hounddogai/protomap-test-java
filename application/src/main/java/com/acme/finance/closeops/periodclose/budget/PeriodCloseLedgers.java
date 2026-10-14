package com.acme.finance.closeops.periodclose.budget;

public final class PeriodCloseLedgers {
    private PeriodCloseLedgers() {}

    /** Starts a period close ledger in status proposed. */
    public static PeriodCloseLedger newPeriodCloseLedger(String code, String name) {
        return new PeriodCloseLedger(code, name, 0, "", 0.0, 0, 0.0, 0, PeriodCloseLedgerStatus.PROPOSED);
    }
}
