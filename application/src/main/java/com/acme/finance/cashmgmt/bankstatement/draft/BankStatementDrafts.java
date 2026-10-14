package com.acme.finance.cashmgmt.bankstatement.draft;

public final class BankStatementDrafts {
    private BankStatementDrafts() {}

    /** Starts a bank statement draft in status idle. */
    public static BankStatementDraft newBankStatementDraft(String code, String title) {
        return new BankStatementDraft(code, title, "", "", 0, BankStatementDraftStatus.IDLE);
    }
}
