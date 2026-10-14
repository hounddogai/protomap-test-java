package com.acme.finance.cashmgmt.bankstatement.snapshot;

public final class ManualBankStatementDrafts {
    private ManualBankStatementDrafts() {}

    /** Starts a manual bank statement draft in status new. */
    public static ManualBankStatementDraft newManualBankStatementDraft(String code, String title) {
        return new ManualBankStatementDraft(code, title, "", 0.0, "", 0, ManualBankStatementDraftStatus.NEW);
    }
}
