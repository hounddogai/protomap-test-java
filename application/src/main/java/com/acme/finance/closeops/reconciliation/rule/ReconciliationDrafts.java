package com.acme.finance.closeops.reconciliation.rule;

import java.util.HashMap;

public final class ReconciliationDrafts {
    private ReconciliationDrafts() {}

    /** Starts a reconciliation draft in status created. */
    public static ReconciliationDraft newReconciliationDraft(String code, String label) {
        return new ReconciliationDraft(code, label, false, new HashMap<>(), 0, ReconciliationDraftStatus.CREATED);
    }
}
