package com.acme.finance.cashmgmt.bankstatement.draft;

public final class BankStatementEntries {
    private BankStatementEntries() {}

    /** Starts a bank statement entry in status draft. */
    public static BankStatementEntry newBankStatementEntry(String code, String title) {
        return new BankStatementEntry(code, title, "", 0.0, "", 0, "", 0.0, 0, "", "", BankStatementEntryStatus.DRAFT);
    }
}
