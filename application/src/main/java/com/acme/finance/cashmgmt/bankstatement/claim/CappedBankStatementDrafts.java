package com.acme.finance.cashmgmt.bankstatement.claim;

public final class CappedBankStatementDrafts {
    private CappedBankStatementDrafts() {}

    /** Starts a capped bank statement draft in status requested. */
    public static CappedBankStatementDraft newCappedBankStatementDraft(String code, String label) {
        return new CappedBankStatementDraft(
                code,
                label,
                0,
                "",
                "",
                0,
                "",
                "",
                0.0,
                "",
                "",
                CappedBankStatementDraftStatus.REQUESTED);
    }
}
