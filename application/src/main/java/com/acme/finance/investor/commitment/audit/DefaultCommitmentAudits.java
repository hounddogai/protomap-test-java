package com.acme.finance.investor.commitment.audit;

public final class DefaultCommitmentAudits {
    private DefaultCommitmentAudits() {}

    /** Starts a default commitment audit in status open. */
    public static DefaultCommitmentAudit newDefaultCommitmentAudit(String code, String name) {
        return new DefaultCommitmentAudit(code, name, 0.0, "", 0, "", DefaultCommitmentAuditStatus.OPEN);
    }
}
