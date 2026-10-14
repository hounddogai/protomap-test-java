package com.acme.finance.cashmgmt.bankstatement.statementdraft;

public final class RollingBankStatementDrafts {
    private RollingBankStatementDrafts() {}

    /** Starts a rolling bank statement draft in status draft. */
    public static RollingBankStatementDraft newRollingBankStatementDraft(String code, String name) {
        return new RollingBankStatementDraft(code, name, "", "", 0, 0, 0, RollingBankStatementDraftStatus.DRAFT);
    }
}
