package com.acme.finance.cashmgmt.bankstatement.snapshot;

public final class BankStatementSnapshots {
    private BankStatementSnapshots() {}

    /** Starts a bank statement snapshot in status proposed. */
    public static BankStatementSnapshot newBankStatementSnapshot(String code, String title) {
        return new BankStatementSnapshot(code, title, 0.0, 0, "", 0, BankStatementSnapshotStatus.PROPOSED);
    }
}
