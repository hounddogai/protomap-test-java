package com.acme.finance.investor.commitment.draft;

import java.util.HashMap;

public final class CommitmentDrafts {
    private CommitmentDrafts() {}

    /** Starts a commitment draft in status open. */
    public static CommitmentDraft newCommitmentDraft(String code, String label) {
        return new CommitmentDraft(code, label, 0, "", 0.0, new HashMap<>(), 0, CommitmentDraftStatus.OPEN);
    }
}
