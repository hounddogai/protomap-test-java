package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;

public final class StrictBankStatementDrafts {
    private StrictBankStatementDrafts() {}

    /** Starts a strict bank statement draft in status planned. */
    public static StrictBankStatementDraft newStrictBankStatementDraft(String code, String name) {
        return new StrictBankStatementDraft(
                code,
                name,
                0.0,
                "",
                0,
                0.0,
                new ArrayList<>(),
                0.0,
                0,
                StrictBankStatementDraftStatus.PLANNED);
    }
}
