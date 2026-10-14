package com.acme.finance.closeops.reconciliation.reconciliationaudit;

public final class StrictReconciliationDrafts {
    private StrictReconciliationDrafts() {}

    /** Starts a strict reconciliation draft in status created. */
    public static StrictReconciliationDraft newStrictReconciliationDraft(String code, String title) {
        return new StrictReconciliationDraft(
                code,
                title,
                0.0,
                "",
                "",
                0.0,
                false,
                false,
                StrictReconciliationDraftStatus.CREATED);
    }
}
