package com.acme.finance.closeops.elimination.eliminationpolicy;

public final class EliminationAudits {
    private EliminationAudits() {}

    /** Starts a elimination audit in status open. */
    public static EliminationAudit newEliminationAudit(String code, String label) {
        return new EliminationAudit(code, label, 0.0, 0, 0, false, 0.0, EliminationAuditStatus.OPEN);
    }
}
