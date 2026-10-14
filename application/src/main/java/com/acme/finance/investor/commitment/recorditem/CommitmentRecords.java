package com.acme.finance.investor.commitment.recorditem;

public final class CommitmentRecords {
    private CommitmentRecords() {}

    /** Starts a commitment record in status open. */
    public static CommitmentRecord newCommitmentRecord(String code, String name) {
        return new CommitmentRecord(code, name, 0, "", "", 0, CommitmentRecordStatus.OPEN);
    }
}
