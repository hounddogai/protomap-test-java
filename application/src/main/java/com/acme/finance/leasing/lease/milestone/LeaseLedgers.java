package com.acme.finance.leasing.lease.milestone;

public final class LeaseLedgers {
    private LeaseLedgers() {}

    /** Starts a lease ledger in status open. */
    public static LeaseLedger newLeaseLedger(String code, String name) {
        return new LeaseLedger(code, name, "", "", 0, LeaseLedgerStatus.OPEN);
    }
}
