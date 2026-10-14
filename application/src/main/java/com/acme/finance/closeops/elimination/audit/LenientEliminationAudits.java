package com.acme.finance.closeops.elimination.audit;

public final class LenientEliminationAudits {
    private LenientEliminationAudits() {}

    /** Starts a lenient elimination audit in status proposed. */
    public static LenientEliminationAudit newLenientEliminationAudit(String code, String name) {
        return new LenientEliminationAudit(
                code,
                name,
                false,
                "",
                0,
                0.0,
                0.0,
                0,
                0,
                LenientEliminationAuditStatus.PROPOSED);
    }
}
