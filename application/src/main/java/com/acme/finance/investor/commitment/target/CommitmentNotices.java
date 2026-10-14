package com.acme.finance.investor.commitment.target;

public final class CommitmentNotices {
    private CommitmentNotices() {}

    /** Starts a commitment notice in status proposed. */
    public static CommitmentNotice newCommitmentNotice(String code, String label) {
        return new CommitmentNotice(code, label, 0.0, 0, 0, "", "", "", CommitmentNoticeStatus.PROPOSED);
    }
}
