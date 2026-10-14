package com.acme.finance.credit.covenant.audit;

public final class CovenantDrafts {
    private CovenantDrafts() {}

    /** Starts a covenant draft in status open. */
    public static CovenantDraft newCovenantDraft(String code, String title) {
        return new CovenantDraft(code, title, "", "", "", 0, 0.0, 0.0, 0, "", 0, CovenantDraftStatus.OPEN);
    }
}
