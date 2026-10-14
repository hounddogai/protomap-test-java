package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;

public final class DefaultBankStatementDrafts {
    private DefaultBankStatementDrafts() {}

    /** Starts a default bank statement draft in status created. */
    public static DefaultBankStatementDraft newDefaultBankStatementDraft(String code, String name) {
        return new DefaultBankStatementDraft(
                code,
                name,
                new ArrayList<>(),
                "",
                0.0,
                DefaultBankStatementDraftStatus.CREATED);
    }
}
