package com.acme.finance.investor.commitment.mapping;

public final class CommitmentEntries {
    private CommitmentEntries() {}

    /** Starts a commitment entry in status open. */
    public static CommitmentEntry newCommitmentEntry(String code, String label) {
        return new CommitmentEntry(code, label, "", 0.0, 0, "", CommitmentEntryStatus.OPEN);
    }
}
