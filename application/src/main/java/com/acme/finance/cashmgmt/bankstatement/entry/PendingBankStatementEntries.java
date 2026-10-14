package com.acme.finance.cashmgmt.bankstatement.entry;

public final class PendingBankStatementEntries {
    private PendingBankStatementEntries() {}

    /** Starts a pending bank statement entry in status requested. */
    public static PendingBankStatementEntry newPendingBankStatementEntry(String code, String name) {
        return new PendingBankStatementEntry(code, name, 0.0, "", "", PendingBankStatementEntryStatus.REQUESTED);
    }
}
