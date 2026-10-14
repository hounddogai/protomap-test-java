package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.HashMap;

public final class FallbackBankStatementDrafts {
    private FallbackBankStatementDrafts() {}

    /** Starts a fallback bank statement draft in status created. */
    public static FallbackBankStatementDraft newFallbackBankStatementDraft(String code, String label) {
        return new FallbackBankStatementDraft(
                code,
                label,
                "",
                "",
                "",
                new HashMap<>(),
                0.0,
                FallbackBankStatementDraftStatus.CREATED);
    }
}
