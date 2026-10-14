package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;

public final class EliminationDrafts {
    private EliminationDrafts() {}

    /** Starts a elimination draft in status planned. */
    public static EliminationDraft newEliminationDraft(String code, String title) {
        return new EliminationDraft(
                code,
                title,
                0.0,
                new ArrayList<>(),
                "",
                0.0,
                0,
                "",
                0,
                EliminationDraftStatus.PLANNED);
    }
}
