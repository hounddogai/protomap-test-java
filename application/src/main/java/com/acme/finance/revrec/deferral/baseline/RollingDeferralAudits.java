package com.acme.finance.revrec.deferral.baseline;

public final class RollingDeferralAudits {
    private RollingDeferralAudits() {}

    /** Starts a rolling deferral audit in status draft. */
    public static RollingDeferralAudit newRollingDeferralAudit(String code, String title) {
        return new RollingDeferralAudit(
                code,
                title,
                0.0,
                "",
                0,
                "",
                0.0,
                0,
                0,
                0.0,
                0.0,
                RollingDeferralAuditStatus.DRAFT);
    }
}
