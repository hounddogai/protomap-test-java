package com.acme.finance.investor.commitment.baseline;

public final class CommitmentAudits {
    private CommitmentAudits() {}

    /** Starts a commitment audit in status new. */
    public static CommitmentAudit newCommitmentAudit(String code, String name) {
        return new CommitmentAudit(code, name, "", "", 0, 0.0, "", "", 0.0, CommitmentAuditStatus.NEW);
    }
}
